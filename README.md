# Coding Exercise: GitHub Integration

A server with a single endpoint to retrieve a GitHub user profile by username.

---

## Prerequisites
- Java SDK 25+ ([Temurin Download](https://adoptium.net/temurin/releases?version=25&os=any&arch=any))

## Build
```bash
./gradlew :user-service:bootJar
```

## Run
```bash
./gradlew :user-service:bootRun
```

## Use

Navigate to `http://localhost:8080/api/github/users/{username}/profile`, replacing `{username}` with the username of the GitHub profile to retreive.

For example: http://localhost:8080/api/github/users/octocat/profile