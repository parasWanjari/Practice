package io.java.practice.java8features;

public interface StaticMethodPractice {

    static int add(int a, int b) {
        return a + b;
    }
}

class Calculator {
    public void calculate(int a, int b) {
        int sum = StaticMethodPractice.add(a, b);
        System.out.println(sum);
    }
}
