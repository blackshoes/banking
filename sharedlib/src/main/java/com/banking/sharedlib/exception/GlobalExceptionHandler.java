package com.banking.sharedlib.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

//Handle exception ở Controller (REST API)
@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(BaseServiceException.class)
    public ResponseEntity<Map<String, Object>> handleServiceException(BaseServiceException ex) {
        Map<String, Object> response = Map.of(
                "error", ex.getMessage(),
                "code", ex.getCode(),
                "timestamp", System.currentTimeMillis()
        );
        return ResponseEntity.status(ex.getCode()).body(response);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, Object>> handleException(Exception ex) {
        Map<String, Object> response = Map.of(
                "error", "Internal Server Error",
                "message", ex.getMessage(),
                "timestamp", System.currentTimeMillis()
        );
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
    }
}
