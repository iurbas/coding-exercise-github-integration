package com.ianurbas.integration.github.user.infrastructure.gateway;

import com.ianurbas.integration.github.user.domain.gateway.GitHubRepositoryGateway;
import com.ianurbas.integration.github.user.domain.model.GitHubRepository;
import com.ianurbas.integration.github.user.infrastructure.client.GitHubApiClient;
import com.ianurbas.integration.github.user.infrastructure.dto.GitHubMinimalRepositoryApiResponseDto;
import com.ianurbas.integration.github.user.infrastructure.mapper.GitHubRepositoryMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class GitHubRepositoryGatewayImpl implements GitHubRepositoryGateway {

    private final GitHubApiClient gitHubApiClient;
    private final GitHubRepositoryMapper gitHubRepositoryMapper;

    @Override
    @Cacheable(value = "repositories", key = "#username")
    public List<GitHubRepository> getGitHubRepositoryListByUsername(String username) {
        List<GitHubMinimalRepositoryApiResponseDto> gitHubMinimalRepositoryApiResponseDtoList = gitHubApiClient.getRepositoryListByUsername(username);
        return gitHubRepositoryMapper.toGitHubRepositoryList(gitHubMinimalRepositoryApiResponseDtoList);
    }
}
