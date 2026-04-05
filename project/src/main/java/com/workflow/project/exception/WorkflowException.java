package com.workflow.project.exception;

import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
public class WorkflowException extends RuntimeException {

    private final String errorCode;
    private final HttpStatus status;

    public WorkflowException(String message, String errorCode, HttpStatus status) {
        super(message);
        this.errorCode = errorCode;
        this.status = status;
    }
}