package com.example.one.exception;


import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.CONFLICT)
public class LoanOperationException extends RuntimeException {
    public LoanOperationException(String message) {
        super(message);
    }
}

