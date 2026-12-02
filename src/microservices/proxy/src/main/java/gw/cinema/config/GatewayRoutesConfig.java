package gw.cinema.config;

import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.function.RequestPredicate;
import org.springframework.web.servlet.function.RouterFunction;
import org.springframework.web.servlet.function.ServerResponse;

import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

import static org.springframework.cloud.gateway.server.mvc.filter.BeforeFilterFunctions.uri;
import static org.springframework.cloud.gateway.server.mvc.handler.GatewayRouterFunctions.route;
import static org.springframework.cloud.gateway.server.mvc.handler.HandlerFunctions.http;
import static org.springframework.cloud.gateway.server.mvc.predicate.GatewayRequestPredicates.path;

@Configuration
public class GatewayRoutesConfig {

    private static final Logger log = LoggerFactory.getLogger(GatewayRoutesConfig.class);
    private static final String ROLL_ATTR = "MIGRATION_ROLL_VALUE";

    @Bean
    public RouterFunction<ServerResponse> multiWeightedRoutes(ProxyProperties properties) {
        List<ProxyProperties.Target> targets = properties.getTargets();
        if (targets.size() < 2) {
            throw new IllegalStateException("В proxy.targets должно быть минимум 2 сервиса (monolith и microservice)");
        }

        ProxyProperties.Target monolith = targets.get(0);
        ProxyProperties.Target microservice = targets.get(1);

        int migrationPercent = properties.isFeatureFlag() ? properties.getMigrationPercent() : 0;

        log.info("=== PROXY CONFIG LOADED === featureFlag={}, migrationPercent={}%, monolith={}, microservice={}",
                properties.isFeatureFlag(), migrationPercent, monolith.getUrl(), microservice.getUrl());

        RequestPredicate toMovieMicroservicePredicate = request -> {
            HttpServletRequest servletReq = request.servletRequest();
            Integer roll = (Integer) servletReq.getAttribute(ROLL_ATTR);
            if (roll == null) {
                roll = ThreadLocalRandom.current().nextInt(100);
                servletReq.setAttribute(ROLL_ATTR, roll);
            }
            return roll < migrationPercent;
        };

//        // 0. 100% трафика с /api/users/** -> монолит
//        RouterFunction<ServerResponse> apiUsersToMonolith = route(monolith.getId())
//                .route(path("/api/users/**"), http())
//                .before(uri(monolith.getUrl()))
//                .build();

        // 1. migrationPercent% трафика с /api/** -> новый микросервис
        RouterFunction<ServerResponse> apiToMicroservice = route(microservice.getId())
                .route(path("/api/movies/**").and(toMovieMicroservicePredicate), http())
                .before(uri(microservice.getUrl()))
                .build();

        // 2. Остальной трафик с /api/** -> старый монолит
        RouterFunction<ServerResponse> apiToMonolith = route(monolith.getId())
                .route(path("/api/**"), http())
                .before(uri(monolith.getUrl()))
                .build();

        // Объединяем по приоритету: от частного к общему
//        return apiUsersToMonolith
//                .and(apiToMicroservice)
//                .and(apiToMonolith);
        return apiToMicroservice
                .and(apiToMonolith);
    }
}
