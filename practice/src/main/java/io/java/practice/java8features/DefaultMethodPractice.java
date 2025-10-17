package io.java.practice.java8features;

public interface DefaultMethodPractice {

    //abstract method
    public void run();

    //default method
    default void start() {
        System.out.println("Default method implementation");
    }
}

class Bike implements DefaultMethodPractice {

    @Override
    public void run() {

    }

    //overriding of default method
    @Override
    public void start() {
        System.out.println("Bike is starting");
    }
}
