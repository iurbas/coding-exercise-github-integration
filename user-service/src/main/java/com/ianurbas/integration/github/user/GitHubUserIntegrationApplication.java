package com.ianurbas.integration.github.user;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication(scanBasePackages = "com.ianurbas.integration.github")
@EnableCaching
public class GitHubUserIntegrationApplication {

    static void main(String[] args) {
        SpringApplication.run(GitHubUserIntegrationApplication.class, args);
    }
}
