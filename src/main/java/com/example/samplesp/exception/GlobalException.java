package com.example.samplesp.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(value = HttpStatus.BAD_REQUEST)
public class GlobalException extends RuntimeException {
    public GlobalException(String message){
        super(message);
    }
}