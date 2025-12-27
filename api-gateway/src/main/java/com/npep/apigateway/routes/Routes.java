package com.npep.apigateway.routes;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.function.RouterFunction;
import org.springframework.web.servlet.function.ServerResponse;


import static org.springframework.cloud.gateway.server.mvc.handler.GatewayRouterFunctions.route;
import static org.springframework.cloud.gateway.server.mvc.handler.HandlerFunctions.http;
import static org.springframework.cloud.gateway.server.mvc.filter.BeforeFilterFunctions.uri;
import static org.springframework.web.servlet.function.RequestPredicates.path;

@Configuration
public class Routes {

    @Bean
    public RouterFunction<ServerResponse> userServiceRoute() {
        return route("user-service")
                .route(path("/api/user/**"), http())
                .before(uri("http://user-service:5551"))
                .build();
    }

    @Bean
    public RouterFunction<ServerResponse> eventServiceRoute() {
        // route all paths starting with /api/events/** to event-service
        return route("event-service")
                .route(path("/api/event/**"), http())
                .before(uri("http://event-service:5552"))  // target service URL
                .build();
    }

    @Bean
    public RouterFunction<ServerResponse> registrationServiceRoute() {
        return route("registration-service")
                .route(path("/api/registration/**"), http())
                .before(uri("http://registration-service:5553"))
                .build();
    }

    @Bean
    public RouterFunction<ServerResponse> notificationServiceRoute() {
        return route("notification-service")
                .route(path("/api/notification/**"), http())
                .before(uri("http://notification-service:5554"))
                .build();
    }

}
