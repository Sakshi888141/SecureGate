package com.securegate.securegate.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;
import org.springframework.http.ResponseEntity;
import org.springframework.http.MediaType;
import org.springframework.http.client.SimpleClientHttpRequestFactory;

@RestController
@RequestMapping("/api/gateway")
public class GatewayController {

    private final RestClient restClient;

    public GatewayController() {

        SimpleClientHttpRequestFactory factory =
                new SimpleClientHttpRequestFactory();

        factory.setConnectTimeout(3000);
        factory.setReadTimeout(5000);

        this.restClient = RestClient.builder()
                .baseUrl("http://127.0.0.1:8082")
                .requestFactory(factory)
                .build();
    }

    @GetMapping("/products")
    public ResponseEntity<String> getProducts() {

        try {
            String response = restClient.get()
                    .uri("/products")
                    .retrieve()
                    .body(String.class);

            return ResponseEntity.ok()
                    .contentType(MediaType.APPLICATION_JSON)
                    .body(response);

        } catch (RestClientException e) {

            return ResponseEntity.status(502)
                    .contentType(MediaType.APPLICATION_JSON)
                    .body("{\"message\":\"Backend service unavailable or returned an error\"}");
        }
    }
}
