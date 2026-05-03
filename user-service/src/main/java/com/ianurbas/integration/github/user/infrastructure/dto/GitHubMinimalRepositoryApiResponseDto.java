package com.ianurbas.integration.github.user.infrastructure.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Builder;

@JsonIgnoreProperties(ignoreUnknown = true)
@Builder
public record GitHubMinimalRepositoryApiResponseDto(
        String name,
        String url // uri
) {
}
