package io.java.practice.DSAPractice;

public class MixedProblems {

    public static int countOccurrence(String str, char ch) {
        char[] c = str.toCharArray();
        int count = 0;

        for (char c1 : c) {
            if (c1 == ch) {
                count++;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        System.out.println(countOccurrence("helloworld", 'l'));
    }
}
