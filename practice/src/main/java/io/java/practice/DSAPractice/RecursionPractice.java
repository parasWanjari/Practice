package io.java.practice.DSAPractice;

public class RecursionPractice {

    public static void dream(int time) {

        if (time > 10) {
            System.out.println("Woke up at " + time);
            return;
        }

        System.out.println("Dreaming at " + time);
        dream(time + 1);
    }

    public static void main(String[] args) {
        dream(0);
    }
}
