package com.ianurbas.integration.github.user.api.controller;

import com.ianurbas.integration.github.user.api.dto.ExceptionResponseDto;
import com.ianurbas.integration.github.user.api.dto.GitHubUserProfileResponseDto;
import com.ianurbas.integration.github.user.domain.exception.GitHubUserNotFoundException;
import com.ianurbas.integration.github.user.infrastructure.client.GitHubApiClient;
import com.ianurbas.integration.github.user.infrastructure.dto.GitHubMinimalRepositoryApiResponseDto;
import com.ianurbas.integration.github.user.infrastructure.dto.GitHubPublicUserApiResponseDto;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.resttestclient.autoconfigure.AutoConfigureTestRestTemplate;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClient;

import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureTestRestTemplate
@ActiveProfiles("test")
public class GitHubUserControllerIntegrationTest {

    private static final String GITHUB_API_USER_RESPONSE_LOGIN = "octocat";
    private static final String GITHUB_API_USER_RESPONSE_NAME = "The Octocat";
    private static final String GITHUB_API_USER_RESPONSE_AVATAR_URL = "https://avatars.githubusercontent.com/u/583231?v=4";
    private static final String GITHUB_API_USER_RESPONSE_LOCATION = "San Francisco";
    private static final String GITHUB_API_USER_RESPONSE_URL = "https://api.github.com/users/octocat";
    private static final String GITHUB_API_USER_RESPONSE_CREATED_AT = "2011-01-25T18:44:36Z";

    private static final String GITHUB_API_REPOSITORY_LIST_RESPONSE_REPOSITORY_NAME = "boysenberry-repo-1";
    private static final String GITHUB_API_REPOSITORY_LIST_RESPONSE_REPOSITORY_URL = "https://api.github.com/repos/octocat/boysenberry-repo-1";

    private static final String EXPECTED_USER_PROFILE_RESPONSE_CREATED_AT = "Tue, 25 Jan 2011 18:44:36 GMT";

    @LocalServerPort
    private int port;

    @MockitoBean
    private GitHubApiClient gitHubApiClient;

    @Autowired
    private RestClient.Builder restClientBuilder;

    private RestClient restClient;

    @BeforeEach
    void setUp() {
        restClient = restClientBuilder
                .baseUrl(String.format("http://localhost:%d", port))
                .build();
    }

    @Test
    void getGitHubUserProfileByUsername_responseMatchesExample() {
        mockGitHubApiUserResponse();
        mockGitHubApiUserRepositoryListResponse();

        String gitHubUserProfileUri = String.format("/api/github/users/%s/profile", GITHUB_API_USER_RESPONSE_LOGIN);
        ResponseEntity<GitHubUserProfileResponseDto> responseEntity = restClient.get()
                .uri(gitHubUserProfileUri)
                .accept(MediaType.APPLICATION_JSON)
                .retrieve()
                .toEntity(GitHubUserProfileResponseDto.class);

        assertEquals(HttpStatus.OK, responseEntity.getStatusCode());
        assertNotNull(responseEntity.getBody());

        GitHubUserProfileResponseDto gitHubUserProfileResponseDto = responseEntity.getBody();
        assertAll("User Profile Response Validation",
                () -> assertEquals(GITHUB_API_USER_RESPONSE_LOGIN, gitHubUserProfileResponseDto.userName()),
                () -> assertEquals(GITHUB_API_USER_RESPONSE_NAME, gitHubUserProfileResponseDto.displayName()),
                () -> assertEquals(GITHUB_API_USER_RESPONSE_AVATAR_URL, gitHubUserProfileResponseDto.avatar()),
                () -> assertEquals(GITHUB_API_USER_RESPONSE_LOCATION, gitHubUserProfileResponseDto.geoLocation()),
                () -> assertNull(gitHubUserProfileResponseDto.email()),
                () -> assertEquals(GITHUB_API_USER_RESPONSE_URL, gitHubUserProfileResponseDto.url()),
                () -> assertEquals(EXPECTED_USER_PROFILE_RESPONSE_CREATED_AT, gitHubUserProfileResponseDto.createdAt()),
                () -> assertNotNull(gitHubUserProfileResponseDto.repos())
        );

        List<GitHubUserProfileResponseDto.GitHubUserProfileRepositoryResponseDto> gitHubUserProfileRepoResponseDtoList = gitHubUserProfileResponseDto.repos();
        assertEquals(1, gitHubUserProfileRepoResponseDtoList.size());

        GitHubUserProfileResponseDto.GitHubUserProfileRepositoryResponseDto boysenberryGitHubUserProfileRepoResponseDto = gitHubUserProfileRepoResponseDtoList.getFirst();
        assertAll("User Profile Repo List Response Validation",
                () -> assertEquals(GITHUB_API_REPOSITORY_LIST_RESPONSE_REPOSITORY_NAME, boysenberryGitHubUserProfileRepoResponseDto.name()),
                () -> assertEquals(GITHUB_API_REPOSITORY_LIST_RESPONSE_REPOSITORY_URL, boysenberryGitHubUserProfileRepoResponseDto.url())
        );
    }

    private void mockGitHubApiUserResponse() {
        GitHubPublicUserApiResponseDto gitHubPublicUserApiResponseDto = GitHubPublicUserApiResponseDto.builder()
                .login(GITHUB_API_USER_RESPONSE_LOGIN)
                .name(GITHUB_API_USER_RESPONSE_NAME)
                .avatarUrl(GITHUB_API_USER_RESPONSE_AVATAR_URL)
                .location(GITHUB_API_USER_RESPONSE_LOCATION)
                .email(null)
                .url(GITHUB_API_USER_RESPONSE_URL)
                .createdAt(GITHUB_API_USER_RESPONSE_CREATED_AT)
                .build();
        when(gitHubApiClient.getUserByUsername(GITHUB_API_USER_RESPONSE_LOGIN))
                .thenReturn(gitHubPublicUserApiResponseDto);
    }

    private void mockGitHubApiUserRepositoryListResponse() {
        GitHubMinimalRepositoryApiResponseDto gitHubMinimalRepositoryApiResponseDto = GitHubMinimalRepositoryApiResponseDto.builder()
                .name(GITHUB_API_REPOSITORY_LIST_RESPONSE_REPOSITORY_NAME)
                .url(GITHUB_API_REPOSITORY_LIST_RESPONSE_REPOSITORY_URL)
                .build();
        when(gitHubApiClient.getRepositoryListByUsername(GITHUB_API_USER_RESPONSE_LOGIN))
                .thenReturn(List.of(gitHubMinimalRepositoryApiResponseDto));
    }

    @Test
    void getGitHubUserProfileByUsername_notFound() {
        String notFoundUsername = UUID.randomUUID().toString();
        String exceptionMessage = UUID.randomUUID().toString();
        when(gitHubApiClient.getUserByUsername(notFoundUsername))
                .thenThrow(new GitHubUserNotFoundException(exceptionMessage));

        String gitHubUserProfileUri = String.format("/api/github/users/%s/profile", notFoundUsername);
        HttpClientErrorException.NotFound exception = assertThrows(HttpClientErrorException.NotFound.class, () -> restClient.get()
                .uri(gitHubUserProfileUri)
                .accept(MediaType.APPLICATION_JSON)
                .retrieve()
                .toEntity(GitHubUserProfileResponseDto.class));

        ExceptionResponseDto exceptionResponseDto = exception.getResponseBodyAs(ExceptionResponseDto.class);
        assertNotNull(exceptionResponseDto);
        assertEquals(exceptionMessage, exceptionResponseDto.message());
    }
}
