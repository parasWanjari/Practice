package io.java.practice;

public class MyCustomException extends RuntimeException {

    public MyCustomException(Exception e) {
        super(e.getMessage());
    }
}
