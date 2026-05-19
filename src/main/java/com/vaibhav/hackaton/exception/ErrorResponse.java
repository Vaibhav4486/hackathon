package com.vaibhav.hackaton.exception;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@AllArgsConstructor
@Builder
public class ErrorResponse 
{
    int status;
    String message;
    private LocalDateTime time;
}
