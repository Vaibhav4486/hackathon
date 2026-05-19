package com.vaibhav.hackaton.exception;

public class ResourceNotFound extends RuntimeException
{
    public ResourceNotFound(String message)
    {
        super(message);
    }
}
