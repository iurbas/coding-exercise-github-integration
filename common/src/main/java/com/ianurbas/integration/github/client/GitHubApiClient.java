package com.ianurbas.integration.github.client;

import lombok.RequiredArgsConstructor;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
@RequiredArgsConstructor
public class GitHubApiClient {

    private final RestClient gitHubRestClient;

    public <T> T get(String uri, Class<T> responseType, Object... uriVars) {
        return gitHubRestClient.get()
                .uri(uri, uriVars)
                .retrieve()
                .body(responseType);
    }

    public  <T> T get(String uri, ParameterizedTypeReference<T> typeRef, Object... uriVars) {
        return gitHubRestClient.get()
                .uri(uri, uriVars)
                .retrieve()
                .body(typeRef);
    }
}
