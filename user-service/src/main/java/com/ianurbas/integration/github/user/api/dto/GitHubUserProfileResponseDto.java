package com.ianurbas.integration.github.user.api.dto;

import jakarta.annotation.Nullable;

import java.util.List;

public record GitHubUserProfileResponseDto(
        String userName,
        @Nullable String displayName,
        String avatar,
        @Nullable String geoLocation,
        @Nullable String email,
        String url,
        String createdAt, // date-time
        List<GitHubUserProfileRepositoryResponseDto> repos
) {
    public record GitHubUserProfileRepositoryResponseDto(
            String name,
            String url
    ) {
    }
}
