# Coding Exercise: GitHub Integration

An application serving endpoints to facilitate integrations with GitHub.



---

## Overview

This repository is configured as a multi-module project for Spring Boot applications/services
that facilitate integrations with GitHub.

Currently, it only includes a single [User Service](#user-service) with a single endpoint to fetch user details
and a list of repositories (referred to as a "Profile" in the context of this project) from GitHub's API.

Additional services can be added as separate modules as needed.

## Getting Started

### Prerequisites
- Java JDK (Version 25+ Recommended) ([Temurin Download](https://adoptium.net/temurin/releases?version=25&os=any&arch=any))
- Git

### Clone the Repository
```bash
git clone https://github.com/iurbas/coding-exercise-github-integration.git
cd coding-exercise-github-integration
```

### Build the Project
```bash
./gradlew build
```

### Run the Application Server
```bash
./gradlew :user-service:bootRun
```

### Use

Navigate to `http://localhost:8080/api/github/users/{username}/profile`,
replacing `{username}` with the username of the GitHub profile to retreive.

For example: http://localhost:8080/api/github/users/octocat/profile

## Services

### User Service

Includes single endpoint to fetch user details and a list of repositories
(referred to as a "Profile" in the context of this project) from GitHub's public API.

Utilizes basic caching to mitigate issues caused by GitHub's API rate limiting.

#### Endpoints

| Method       | Endpoint                               | Description                                               |
|--------------|----------------------------------------|-----------------------------------------------------------|
| GET          | `/api/github/users/{username}/profile` | Fetch user profile for user with username of `{username}` |

#### Configuration

Application configuration managed via [/user-service/src/main/resources/application.yaml](user-service/src/main/resources/application.yaml)

## Design Considerations

### Architecture

Although there is currently only a single use case to fetch GitHub user/repository details,
this project was structured as a multi-module project with the assumption that there would be
additional use cases pertaining to integrating with GitHub.

While the service may lend itself well to running as a lambda, it is instead hosted by an
application server due to client requirement to "Stand up a server".

The User Service's package structure was chosen with "Domain-Driven Design" in mind,
mostly to demonstrate the concept - it is likely overkill for this simple use case.

### Java / Spring Boot / Etc.

Java with Spring Boot was chosen for this project due to the specific client requirement of
"Our core services are written in Java/Spring Boot; therefore, we ask you to complete the
assignment utilizing those two languages", and because the current development team is
already familiar with these technologies.

The Spring Boot framework was used as heavily as possible to demonstrate the fundamental concepts
of building a "Spring Boot Application", including 'web' to stand up the server, 'restclient' to
communicate with GitHub's API, 'cache' (with Caffeine) to cache GitHub API responses to mitigate rate-limiting issues,
and 'actuator' for monitoring server health and cache utilization.

Lombok and MapStruct were utilized to reduce boilerplate code whenever possible.

## Open Issues

Due to time constraints, there is still a fair amount of work needed for this service to be "production ready":

### Documentation

OpenAPI should be used to generate documentation for the rest client interface.

Javadoc needs to be added to all interface and service methods.

### Api Versioning

The current User Service API is unversioned, which will complicate making any API changes down-the-line.
To address this concern, the User Service API should be versioned.

### GitHub API Version Pinning

To ensure that changes to GitHub's API do not break this integration,
the GitHub API client should be adjusted to specify the version of GitHub's API via appropriate headers.

### GitHub API Rate-Limiting

Although caching is used to mitigate rate-limiting issues, the GitHub API client should be updated to
support retries with appropriate backoff to further mitigate these issues.

### GitHub API Pagination

The User Service currently utilizes a GitHub API to fetch a list of user repositories that implements
paginated responses. This means that for users with many repositories, only a subset of those repositories
may be presented to the user. Due to GitHub API rate-limiting, it may not be practical or possible
to iteravely request all pages of the repository list to include in a single response to the user.
Additionally, the current API response structure (user details with a list of repositores in a single response)
does not lend itself well to supporting pagination for repositories. Additional discussion and considering
are needed to identify an appropriate solution to this problem.

### Security

The endpoint in this project is currently unsecured. This is probably fine considering it does not expose
any sensitive data, but as additional services are added, authentication/authorization mechanisms should
be considered. Spring Security with role-based authorization would be a good choice for this project.

### Vulnerability Scanning

CodeQL and/or DependaBot scanning should be configured for this repository to identify vulnerabilities
within the project and its dependencies.

### Code Quality

SonarCloud with Jacoco test coverage reporting should be used to help maintain a high quality standard
for this project.

It should be noted that tests are currently limited to a limited number of high-level integration tests.
While there is not a lot of business logic to currently cover, this project would benefit from
additions of more targeted unit tests.

Spotless automated code formatting should be used to enforce appropriate code styling throughout the project.

### Logging

There is currently no logging within this project. While not a significant concern given the current simplicity,
as the project grows, Slf4j with Logback should be utilized to log activity of interest to facilitate
troubleshooting production issues.

### Release and Deployment

Recommend defining Cloud infrastructure for this project via Terraform, with release tagging on every push
to 'main' with automated deployment to development/test/uat environments, and a manually triggered
deployment workflow to promote to production.
