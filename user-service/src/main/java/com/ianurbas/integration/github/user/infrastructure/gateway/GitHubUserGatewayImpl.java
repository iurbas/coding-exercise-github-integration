package com.ianurbas.integration.github.user.infrastructure.gateway;

import com.ianurbas.integration.github.user.domain.gateway.GitHubUserGateway;
import com.ianurbas.integration.github.user.domain.model.GitHubUser;
import com.ianurbas.integration.github.user.infrastructure.client.GitHubUserApiClient;
import com.ianurbas.integration.github.user.infrastructure.dto.GitHubPublicUserApiResponseDto;
import com.ianurbas.integration.github.user.infrastructure.mapper.GitHubUserMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class GitHubUserGatewayImpl implements GitHubUserGateway {

    private final GitHubUserApiClient gitHubUserApiClient;
    private final GitHubUserMapper gitHubUserMapper;

    @Override
    public GitHubUser getGitHubUserByUsername(String username) {
        GitHubPublicUserApiResponseDto gitHubPublicUserApiResponseDto = gitHubUserApiClient.getUserByUsername(username);
        return gitHubUserMapper.toGitHubUser(gitHubPublicUserApiResponseDto);
    }
}
