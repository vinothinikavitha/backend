package com.example.Taskguard.exception;

public class CapacityExceededException extends RuntimeException {

    public CapacityExceededException(String msg)
     {
        super(msg);
    }
    
}
