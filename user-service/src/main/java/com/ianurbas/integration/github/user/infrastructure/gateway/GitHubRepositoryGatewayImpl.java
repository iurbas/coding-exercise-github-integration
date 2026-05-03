package com.ianurbas.integration.github.user.infrastructure.gateway;

import com.ianurbas.integration.github.user.domain.gateway.GitHubRepositoryGateway;
import com.ianurbas.integration.github.user.domain.model.GitHubRepository;
import com.ianurbas.integration.github.user.infrastructure.client.GitHubRepositoryApiClient;
import com.ianurbas.integration.github.user.infrastructure.dto.GitHubMinimalRepositoryApiResponseDto;
import com.ianurbas.integration.github.user.infrastructure.mapper.GitHubRepositoryMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class GitHubRepositoryGatewayImpl implements GitHubRepositoryGateway {

    private final GitHubRepositoryApiClient gitHubRepositoryApiClient;
    private final GitHubRepositoryMapper gitHubRepositoryMapper;

    @Override
    public List<GitHubRepository> getGitHubRepositoryListByUsername(String username) {
        List<GitHubMinimalRepositoryApiResponseDto> gitHubMinimalRepositoryApiResponseDtoList = gitHubRepositoryApiClient.getRepositoryListByUsername(username);
        return gitHubRepositoryMapper.toGitHubRepositoryList(gitHubMinimalRepositoryApiResponseDtoList);
    }
}
