package com.ianurbas.integration.github.user.api.controller;

import com.ianurbas.integration.github.user.api.dto.GitHubUserProfileResponseDto;
import com.ianurbas.integration.github.user.api.mapper.GitHubUserProfileMapper;
import com.ianurbas.integration.github.user.application.service.GitHubUserService;
import com.ianurbas.integration.github.user.domain.model.GitHubUserProfile;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/github/users")
@RequiredArgsConstructor
public class GitHubUserController {

    private final GitHubUserService gitHubUserService;
    private final GitHubUserProfileMapper gitHubUserProfileMapper;

    @GetMapping("/{username}/profile")
    public ResponseEntity<GitHubUserProfileResponseDto> getGitHubUserProfileByUsername(@PathVariable String username) {
        GitHubUserProfile gitHubUserProfile = gitHubUserService.getGitHubUserProfileByUsername(username);
        GitHubUserProfileResponseDto gitHubUserProfileResponseDto = gitHubUserProfileMapper.toGitHubUserProfileResponseDto(gitHubUserProfile);
        return ResponseEntity.ok(gitHubUserProfileResponseDto);
    }
}
