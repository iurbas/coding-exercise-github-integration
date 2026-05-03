package com.ianurbas.integration.github.user.infrastructure.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.annotation.Nullable;
import lombok.Builder;

@JsonIgnoreProperties(ignoreUnknown = true)
@Builder
public record GitHubPublicUserApiResponseDto(
        String login,
        @Nullable String name,
        String avatarUrl, // uri
        @Nullable String location,
        @Nullable String email,
        String url, // uri
        String createdAt // date-time
) {
}
