package com.ianurbas.integration.github.user.infrastructure.mapper;

import com.ianurbas.integration.github.user.domain.model.GitHubRepository;
import com.ianurbas.integration.github.user.infrastructure.dto.GitHubMinimalRepositoryApiResponseDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface GitHubRepositoryMapper {

    @Mapping(source = "gitHubMinimalRepositoryApiResponseDto.name", target = "name")
    @Mapping(source = "gitHubMinimalRepositoryApiResponseDto.url", target = "url")
    GitHubRepository toGitHubRepository(GitHubMinimalRepositoryApiResponseDto gitHubMinimalRepositoryApiResponseDto);

    List<GitHubRepository> toGitHubRepositoryList(List<GitHubMinimalRepositoryApiResponseDto> gitHubMinimalRepositoryApiResponseDtoList);
}
