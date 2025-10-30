package io.java.practice;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MyCustomException.class)
    public ResponseEntity<?> userNotFound(MyCustomException e) {
        return new ResponseEntity<>("User not found" + e.getMessage(), HttpStatus.NOT_FOUND);
    }
}
