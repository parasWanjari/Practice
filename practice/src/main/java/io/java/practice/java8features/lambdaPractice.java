package io.java.practice.java8features;

import java.util.function.Function;

@FunctionalInterface
interface myInterface{
    void execute();
}

public class lambdaPractice {

    // syntax for lambda
    Runnable r = () -> System.out.println("Hello");
    Function<String, Integer> length = s -> s.length();

}
