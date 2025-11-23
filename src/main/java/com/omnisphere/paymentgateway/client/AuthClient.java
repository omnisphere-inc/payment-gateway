package com.omnisphere.paymentgateway.client;

import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

@Component
public class AuthClient {

    private final WebClient client = WebClient.create("http://auth-service:8080");

    public String fetchAuth(String id) {
        return client.get()
                .uri("/v2/auth/" + id)
                .retrieve()
                .bodyToMono(String.class)
                .block();
    }
}
