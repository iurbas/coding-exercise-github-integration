package com.ianurbas.integration.github.user.infrastructure.mapper;

import com.ianurbas.integration.github.user.domain.model.GitHubUser;
import com.ianurbas.integration.github.user.infrastructure.dto.GitHubPublicUserApiResponseDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface GitHubUserMapper {

    @Mapping(source = "gitHubPublicUserApiResponseDto.login", target = "username")
    @Mapping(source = "gitHubPublicUserApiResponseDto.name", target = "name")
    @Mapping(source = "gitHubPublicUserApiResponseDto.avatarUrl", target = "avatarUrl")
    @Mapping(source = "gitHubPublicUserApiResponseDto.location", target = "location")
    @Mapping(source = "gitHubPublicUserApiResponseDto.email", target = "email")
    @Mapping(source = "gitHubPublicUserApiResponseDto.url", target = "url")
    @Mapping(target = "createdAt", expression = "java(java.time.Instant.parse(gitHubPublicUserApiResponseDto.createdAt()))")
    GitHubUser toGitHubUser(GitHubPublicUserApiResponseDto gitHubPublicUserApiResponseDto);
}
