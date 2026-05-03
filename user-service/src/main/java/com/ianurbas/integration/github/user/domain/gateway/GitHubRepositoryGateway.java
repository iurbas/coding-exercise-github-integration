package com.ianurbas.integration.github.user.domain.gateway;

import com.ianurbas.integration.github.user.domain.model.GitHubRepository;

import java.util.List;

public interface GitHubRepositoryGateway {

    List<GitHubRepository> getGitHubRepositoryListByUsername(String username);
}
