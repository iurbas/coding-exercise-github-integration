package com.ianurbas.integration.github.user.api.mapper;

import com.ianurbas.integration.github.user.api.dto.GitHubUserProfileResponseDto;
import com.ianurbas.integration.github.user.domain.model.GitHubRepository;
import com.ianurbas.integration.github.user.domain.model.GitHubUserProfile;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface GitHubUserProfileMapper {

    @Mapping(source = "gitHubUserProfile.gitHubUser.username", target = "userName")
    @Mapping(source = "gitHubUserProfile.gitHubUser.name", target = "displayName")
    @Mapping(source = "gitHubUserProfile.gitHubUser.avatarUrl", target = "avatar")
    @Mapping(source = "gitHubUserProfile.gitHubUser.location", target = "geoLocation")
    @Mapping(source = "gitHubUserProfile.gitHubUser.email", target = "email")
    @Mapping(source = "gitHubUserProfile.gitHubUser.url", target = "url")
    @Mapping(target = "createdAt",
            expression = "java(java.time.format.DateTimeFormatter.RFC_1123_DATE_TIME.withZone(java.time.ZoneId.of(\"GMT\")).format(gitHubUserProfile.gitHubUser().createdAt()))")
    @Mapping(source = "gitHubUserProfile.gitHubRepositoryList", target = "repos")
    GitHubUserProfileResponseDto toGitHubUserProfileResponseDto(GitHubUserProfile gitHubUserProfile);

    @Mapping(source = "gitHubRepository.name", target = "name")
    @Mapping(source = "gitHubRepository.url", target = "url")
    GitHubUserProfileResponseDto.GitHubUserProfileRepositoryResponseDto toGitHubUserProfileRepositoryResponseDto(GitHubRepository gitHubRepository);
}
