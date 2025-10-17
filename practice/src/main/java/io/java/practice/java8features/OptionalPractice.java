package io.java.practice.java8features;

import java.util.Optional;

public class OptionalPractice {

    static void displayName(String name){
        System.out.println(name);
    }

    public static void main(String[] args) throws Throwable {
        String name = null;

        displayName(name);

        Optional isOptional = Optional.empty();

        // ways to get values from optional without directly using .get() method
        isOptional.orElse("default");   //  returns value or default
        isOptional.orElseGet(() -> "default");   //
        isOptional.orElseThrow(() -> new RuntimeException("No value"));

        boolean istruye = isOptional.isPresent();
        if (istruye){
            //isOptional.map(value -> System.out.println(value));
        }

        //multiple operations on optional
        Optional<String> result = Optional.of("    hello    ")
                .map(String::trim)
                .filter(s-> !s.isEmpty())
                .map(String::toUpperCase);

        System.out.println(result.get());
    }
}
