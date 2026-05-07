package com.nova.exception;

import org.springframework.http.HttpStatus;

import lombok.Data;

@Data
public class GenericException extends RuntimeException {
    
    private String description;
    private HttpStatus httpStatus;

    public GenericException(String description, HttpStatus httpStatus) {
        this.description = description;
        this.httpStatus = httpStatus;
    }
}
