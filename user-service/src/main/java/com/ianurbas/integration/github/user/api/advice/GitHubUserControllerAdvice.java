package com.ianurbas.integration.github.user.api.advice;

import com.ianurbas.integration.github.user.api.dto.ExceptionResponseDto;
import com.ianurbas.integration.github.user.domain.exception.GitHubUserNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GitHubUserControllerAdvice {

    @ExceptionHandler(GitHubUserNotFoundException.class)
    public ResponseEntity<?> handleUserNotFoundException(GitHubUserNotFoundException e) {
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(new ExceptionResponseDto(e.getMessage()));
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<?> handleUnexpectedException(Exception e) {
        return ResponseEntity
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(new ExceptionResponseDto(e.getMessage()));
    }
}
