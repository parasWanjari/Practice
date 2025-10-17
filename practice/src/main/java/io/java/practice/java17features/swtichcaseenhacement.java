package io.java.practice.java17features;

public class swtichcaseenhacement {

    public static void getDays(String day) {
        switch (day) {
            case "SUNDAY" -> System.out.println("sunday");
            case "MONDAY" -> System.out.println("monday");
        }
    }

    public static void main(String[] args) {
        getDays("MONDAY");
    }
}
