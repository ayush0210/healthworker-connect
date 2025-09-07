package com.example.Health.Worker.Management.Worker.apiExceptions;

import com.example.Health.Worker.Management.Worker.apiExceptions.ExternalApiException;
import com.example.Health.Worker.Management.Worker.apiExceptions.ExternalApiException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ExternalApiException.class)
    public ResponseEntity<Map<String, String>> handleExternalApiError(com.example.Health.Worker.Management.Worker.apiExceptions.ExternalApiException ex) {
        return ResponseEntity
                .status(HttpStatus.BAD_GATEWAY) // 502 → upstream service error
                .body(Map.of(
                        "error", ex.getMessage(),
                        "code", "502"
                ));
    }


}
