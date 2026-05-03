package com.ianurbas.integration.github.user.application.service;

import com.ianurbas.integration.github.user.domain.gateway.GitHubRepositoryGateway;
import com.ianurbas.integration.github.user.domain.gateway.GitHubUserGateway;
import com.ianurbas.integration.github.user.domain.model.GitHubUserProfile;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class GitHubUserService {

    private final GitHubUserGateway gitHubUserGateway;
    private final GitHubRepositoryGateway gitHubRepositoryGateway;

    public GitHubUserProfile getGitHubUserProfileByUsername(String username) {
        var gitHubUser = gitHubUserGateway.getGitHubUserByUsername(username);
        var gitHubRepositoryList = gitHubRepositoryGateway.getGitHubRepositoryListByUsername(username);

        return new GitHubUserProfile(gitHubUser, gitHubRepositoryList);
    }
}
