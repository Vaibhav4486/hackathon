package com.vaibhav.hackaton.exception;

import java.time.LocalDateTime;

import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler 
{
    @ExceptionHandler(ResourceNotFound.class)
    public ErrorResponse resourceNotFound(ResourceNotFound message)
    {
        ErrorResponse err=ErrorResponse.builder()
                       .status(404)
                       .message(message.getMessage())
                       .time(LocalDateTime.now())
                       .build();
        return err;
                

    }
}
