package gw.cinema.config;

import jakarta.servlet.http.HttpServletRequest;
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

    private static final String CHOSEN_ROUTE_ATTR = "CHOSEN_WEIGHTED_ROUTE";

    @Bean
    public RouterFunction<ServerResponse> multiWeightedRoutes(ProxyProperties properties) {
        List<ProxyProperties.Target> targets = properties.getTargets();
        if (targets.isEmpty()) {
            throw new IllegalStateException("Список proxy.targets в application.yml не должен быть пустым");
        }

        // Если feature-flag выключен — 100% трафика идет на первый маршрут
        if (!properties.isFeatureFlag()) {
            ProxyProperties.Target primary = targets.getFirst();
            return route(primary.getId())
                    .route(path("/**"), http())
                    .before(uri(primary.getUrl()))
                    .build();
        }

        // Если у последнего маршрута вес 0, вычисляем остаток от 100
        int assignedSum = targets.stream().mapToInt(ProxyProperties.Target::getWeight).sum();
        ProxyProperties.Target last = targets.getLast();
        if (last.getWeight() == 0 && assignedSum < 100) {
            last.setWeight(100 - assignedSum);
        }

        int totalWeight = targets.stream().mapToInt(ProxyProperties.Target::getWeight).sum();

        RouterFunction<ServerResponse> combinedRoutes = null;

        for (ProxyProperties.Target target : targets) {
            RequestPredicate weightPredicate = request -> {
                HttpServletRequest servletRequest = request.servletRequest();
                String chosenId = (String) servletRequest.getAttribute(CHOSEN_ROUTE_ATTR);
                if (chosenId == null) {
                    chosenId = pickTargetId(targets, totalWeight);
                    servletRequest.setAttribute(CHOSEN_ROUTE_ATTR, chosenId);
                }
                return target.getId().equals(chosenId);
            };

            RouterFunction<ServerResponse> currentRoute = route(target.getId())
                    .route(path("/**").and(weightPredicate), http())
                    .before(uri(target.getUrl()))
                    .build();

            combinedRoutes = (combinedRoutes == null)
                    ? currentRoute
                    : combinedRoutes.and(currentRoute);
        }

        return combinedRoutes;
    }

    private String pickTargetId(List<ProxyProperties.Target> targets, int totalWeight) {
        int roll = ThreadLocalRandom.current().nextInt(totalWeight);
        int cumulative = 0;
        for (ProxyProperties.Target target : targets) {
            cumulative += target.getWeight();
            if (roll < cumulative) {
                return target.getId();
            }
        }
        return targets.getLast().getId();
    }
}



