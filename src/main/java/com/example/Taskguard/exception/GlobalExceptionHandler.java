package com.example.Taskguard.exception;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
    

    @ExceptionHandler(MethodArgumentNotValidException.class)
        public ResponseEntity<Map<String,String>> handle(MethodArgumentNotValidException e){
            Map<String,String> error=new HashMap<>();
            e.getBindingResult().getFieldErrors().forEach(err->error.put(err.getField(),err.getDefaultMessage()));
            return ResponseEntity.status(400).body(error);
        }
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<?> handleResource(ResourceNotFoundException e){
        return ResponseEntity.status(404).body(e.getMessage());

    }
    @ExceptionHandler(ProjectCodeAlreadyExistsException.class)
    public ResponseEntity<?> handleResource(ProjectCodeAlreadyExistsException e){
        return ResponseEntity.status(403).body(e.getMessage());
}
   @ExceptionHandler(UnauthorizedActionException.class)
    public ResponseEntity<?> handleResource(UnauthorizedActionException e){
        return ResponseEntity.status(403).body(e.getMessage());
    }
    @ExceptionHandler(CapacityExceededException.class)
    public ResponseEntity<?> handleResource(CapacityExceededException e){
        return ResponseEntity.status(404).body(e.getMessage());
    }
}