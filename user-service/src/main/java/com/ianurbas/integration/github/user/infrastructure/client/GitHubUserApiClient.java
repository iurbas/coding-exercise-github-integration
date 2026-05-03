package com.ianurbas.integration.github.user.infrastructure.client;

import com.ianurbas.integration.github.client.GitHubApiClient;
import com.ianurbas.integration.github.user.infrastructure.dto.GitHubPublicUserApiResponseDto;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class GitHubUserApiClient {

    @Value("${github.api.users.username.uri}")
    private String userUri;

    private final GitHubApiClient gitHubApiClient;

    public GitHubPublicUserApiResponseDto getUserByUsername(String username) {
        return gitHubApiClient.get(userUri,
                GitHubPublicUserApiResponseDto.class,
                username);
    }
}
