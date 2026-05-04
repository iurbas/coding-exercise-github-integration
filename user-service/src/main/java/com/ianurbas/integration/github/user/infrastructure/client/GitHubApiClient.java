package com.ianurbas.integration.github.user.infrastructure.client;

import com.ianurbas.integration.github.user.domain.exception.GitHubUserNotFoundException;
import com.ianurbas.integration.github.user.infrastructure.dto.GitHubMinimalRepositoryApiResponseDto;
import com.ianurbas.integration.github.user.infrastructure.dto.GitHubPublicUserApiResponseDto;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.util.List;

@Component
@RequiredArgsConstructor
public class GitHubApiClient {

    private static final String USER_NOT_FOUND_MESSAGE_FORMAT = "User not found: %s";

    @Qualifier("gitHubApiRestClient")
    private final RestClient gitHubApiRestClient;

    @Value("${github.api.users.username.uri}")
    private String userUri;

    @Value("${github.api.users.username.repos.uri}")
    private String userRepositoryListUri;

    public GitHubPublicUserApiResponseDto getUserByUsername(String username) {
        return gitHubApiRestClient.get()
                .uri(userUri, username)
                .retrieve()
                .onStatus(status -> status.equals(HttpStatus.NOT_FOUND), (_, _) -> {
                    throw new GitHubUserNotFoundException(String.format(USER_NOT_FOUND_MESSAGE_FORMAT, username));
                })
                .body(GitHubPublicUserApiResponseDto.class);
    }

    public List<GitHubMinimalRepositoryApiResponseDto> getRepositoryListByUsername(String username) {
        return gitHubApiRestClient.get()
                .uri(userRepositoryListUri, username)
                .retrieve()
                .onStatus(status -> status.equals(HttpStatus.NOT_FOUND), (_, _) -> {
                    throw new GitHubUserNotFoundException(String.format(USER_NOT_FOUND_MESSAGE_FORMAT, username));
                })
                .body(new ParameterizedTypeReference<>() {});
    }
}
