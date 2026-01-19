package com.example.demo.exception;

import lombok.Data;
import lombok.EqualsAndHashCode;
import org.springframework.http.HttpStatus;

@Data
@EqualsAndHashCode(callSuper = false)
public class ApplicationException extends RuntimeException{

    private final HttpStatus status;

    public ApplicationException(String message) {
        super(message);
        this.status = HttpStatus.BAD_REQUEST;
    }

    public ApplicationException(String message, HttpStatus status) {
        super(message);
        this.status = status;
    }
}

