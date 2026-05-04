package com.ianurbas.integration.github.user.infrastructure.config;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class GitHubApiClientConfig {

    @Value("${github.api.base-url}")
    private String baseUrl;

    @Bean
    @Qualifier("gitHubApiRestClient")
    RestClient gitHubApiRestClient(RestClient.Builder restClientBuilder) {
        return restClientBuilder
                .baseUrl(baseUrl)
                .build();
    }
}
