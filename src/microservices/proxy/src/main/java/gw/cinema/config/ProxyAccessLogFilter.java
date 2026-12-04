package gw.cinema.config;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cloud.gateway.server.mvc.common.MvcUtils;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class ProxyAccessLogFilter extends OncePerRequestFilter {

    private static final Logger log = LoggerFactory.getLogger(ProxyAccessLogFilter.class);

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {
        long start = System.currentTimeMillis();
        String query = request.getQueryString() != null ? "?" + request.getQueryString() : "";
        String incoming = request.getMethod() + " " + request.getRequestURI() + query;

        try {
            filterChain.doFilter(request, response);
        } finally {
            long ms = System.currentTimeMillis() - start;
            Object routeId = request.getAttribute(MvcUtils.GATEWAY_ROUTE_ID_ATTR);
            Object targetUrl = request.getAttribute(MvcUtils.GATEWAY_REQUEST_URL_ATTR);

            log.info("GATEWAY | In: [{}] -> Route: [{}] | Target: [{}] | Status: {} | {} ms",
                    incoming,
                    routeId,
                    targetUrl,
                    response.getStatus(),
                    ms);
        }
    }
}

