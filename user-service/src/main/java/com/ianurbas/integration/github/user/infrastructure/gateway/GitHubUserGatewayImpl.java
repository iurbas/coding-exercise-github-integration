package com.ianurbas.integration.github.user.infrastructure.gateway;

import com.ianurbas.integration.github.user.domain.gateway.GitHubUserGateway;
import com.ianurbas.integration.github.user.domain.model.GitHubUser;
import com.ianurbas.integration.github.user.infrastructure.client.GitHubApiClient;
import com.ianurbas.integration.github.user.infrastructure.dto.GitHubPublicUserApiResponseDto;
import com.ianurbas.integration.github.user.infrastructure.mapper.GitHubUserMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class GitHubUserGatewayImpl implements GitHubUserGateway {

    private final GitHubApiClient gitHubApiClient;
    private final GitHubUserMapper gitHubUserMapper;

    @Override
    @Cacheable(value = "users", key = "#username")
    public GitHubUser getGitHubUserByUsername(String username) {
        GitHubPublicUserApiResponseDto gitHubPublicUserApiResponseDto = gitHubApiClient.getUserByUsername(username);
        return gitHubUserMapper.toGitHubUser(gitHubPublicUserApiResponseDto);
    }
}
