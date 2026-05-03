package com.ianurbas.integration.github.user.domain.model;

import java.util.List;

public record GitHubUserProfile(
        GitHubUser gitHubUser,
        List<GitHubRepository> gitHubRepositoryList
) {
}
