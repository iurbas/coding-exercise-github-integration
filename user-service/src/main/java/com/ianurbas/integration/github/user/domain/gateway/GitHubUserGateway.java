package com.ianurbas.integration.github.user.domain.gateway;

import com.ianurbas.integration.github.user.domain.model.GitHubUser;

public interface GitHubUserGateway {

    GitHubUser getGitHubUserByUsername(String username);
}
