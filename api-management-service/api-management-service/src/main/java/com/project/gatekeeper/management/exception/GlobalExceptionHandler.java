package com.project.gatekeeper.management.exception;

import com.project.gatekeeper.management.responseDto.ErrorResponse;
import jakarta.validation.ValidationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler
    public ResponseEntity<ErrorResponse> handleApiException(ApiException ex) {
       return response (ex.getStatus(),ex.getMessage(),null);
    }

    @ExceptionHandler
    public ResponseEntity<ErrorResponse> handleValidation(MethodArgumentNotValidException ex) {
        Map<String,String> errors = new LinkedHashMap<>();

        ex.getBindingResult().getFieldErrors().forEach(error -> {
            errors.put(error.getField(), error.getDefaultMessage());
        });

        return response (HttpStatus.BAD_REQUEST,"Request validation failed",errors);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleUnexpected(Exception ex) {
        return response (HttpStatus.INTERNAL_SERVER_ERROR,
                "Unexpected Server Error",null);
    }


    private ResponseEntity<ErrorResponse>  response (HttpStatus status, String message,
                                                    Map<String, String> errors) {
        ErrorResponse body = new ErrorResponse(message, status.value(), errors, LocalDateTime.now());
        return ResponseEntity.status(status).body(body);
    }
}
