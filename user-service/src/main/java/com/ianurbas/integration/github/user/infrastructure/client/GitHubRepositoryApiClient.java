package com.ianurbas.integration.github.user.infrastructure.client;

import com.ianurbas.integration.github.client.GitHubApiClient;
import com.ianurbas.integration.github.user.infrastructure.dto.GitHubMinimalRepositoryApiResponseDto;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class GitHubRepositoryApiClient {

    @Value("${github.api.users.username.repos.uri}")
    private String userRepositoryListUri;

    private final GitHubApiClient gitHubApiClient;

    public List<GitHubMinimalRepositoryApiResponseDto> getRepositoryListByUsername(String username) {
        return gitHubApiClient.get(userRepositoryListUri,
                new ParameterizedTypeReference<>() {},
                username);
    }
}
