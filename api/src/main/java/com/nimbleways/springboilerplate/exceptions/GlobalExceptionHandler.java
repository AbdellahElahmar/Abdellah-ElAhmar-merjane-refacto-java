package com.nimbleways.springboilerplate.exceptions;

import com.nimbleways.springboilerplate.dto.error.ApiErrorResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(OrderNotFoundException.class)
    public ResponseEntity<ApiErrorResponse> handleOrderNotFound(OrderNotFoundException exception) {
        HttpStatus status = HttpStatus.NOT_FOUND;
        ApiErrorResponse response = new ApiErrorResponse(status.value(), exception.getMessage());
        return ResponseEntity.status(status).body(response);
    }

    @ExceptionHandler(UnsupportedProductTypeException.class)
    public ResponseEntity<ApiErrorResponse> handleUnsupportedProductType(UnsupportedProductTypeException exception) {
        HttpStatus status = HttpStatus.INTERNAL_SERVER_ERROR;
        ApiErrorResponse response = new ApiErrorResponse(status.value(), exception.getMessage());
        return ResponseEntity.status(status).body(response);
    }
}

