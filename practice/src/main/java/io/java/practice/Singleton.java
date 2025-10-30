package io.java.practice;

public class Singleton {

    private static Singleton instance;

    public Singleton() {
        if (instance == null) {
            instance = new Singleton();
        }
    }
}
