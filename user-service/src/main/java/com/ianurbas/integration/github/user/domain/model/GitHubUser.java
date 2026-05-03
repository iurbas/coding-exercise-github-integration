package com.ianurbas.integration.github.user.domain.model;

import jakarta.annotation.Nullable;

import java.time.Instant;

public record GitHubUser(
        String username,
        @Nullable String name,
        String avatarUrl,
        @Nullable String location,
        @Nullable String email,
        String url,
        Instant createdAt
) {
}
