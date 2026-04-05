package com.workflow.project.exception;

import com.workflow.project.dto.ApiErrorResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(WorkflowException.class)
    public ResponseEntity<ApiErrorResponse> handleCustomException(WorkflowException ex) {

        ApiErrorResponse response = new ApiErrorResponse(
                false,
                ex.getErrorCode(),
                ex.getMessage()
        );

        return new ResponseEntity<>(response, ex.getStatus());
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiErrorResponse> handleGenericException(Exception ex) {

        ApiErrorResponse response = new ApiErrorResponse(
                false,
                "INTERNAL_SERVER_ERROR",
                ex.getMessage()
        );

        return ResponseEntity.internalServerError().body(response);
    }
}