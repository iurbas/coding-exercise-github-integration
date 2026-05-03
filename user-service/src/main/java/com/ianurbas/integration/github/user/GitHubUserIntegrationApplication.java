package com.ianurbas.integration.github.user;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "com.ianurbas.integration.github")
public class GitHubUserIntegrationApplication {

    static void main(String[] args) {
        SpringApplication.run(GitHubUserIntegrationApplication.class, args);
    }
}
