package com.example.Taskguard.exception;

public class ProjectCodeAlreadyExistsException extends RuntimeException{
    public ProjectCodeAlreadyExistsException(String msg)
    {
        super(msg);
    }
}
