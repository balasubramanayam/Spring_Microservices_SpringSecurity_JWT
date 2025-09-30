package com.microservice.filter;
import java.util.List;
import java.util.function.Predicate;

import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.stereotype.Component;

@Component
public class RouteValidator {

    public Predicate<ServerHttpRequest> isSecured = request -> {
        List<String> openApiEndpoints = List.of("/api/user/register", "/api/user/login");
        return openApiEndpoints.stream().noneMatch(uri -> request.getURI().getPath().contains(uri));
    };
}
