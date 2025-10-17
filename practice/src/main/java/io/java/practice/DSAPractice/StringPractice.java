package io.java.practice.DSAPractice;

import java.util.*;

public class StringPractice {

    public static void compressString(String text) {
        int count = 1;
        char[] chars = text.toCharArray();
        Character start = chars[0];
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(start);
        for (int i = 1; i < chars.length; i++) {
            if (chars[i] == start) {
                count++;
            } else {
                stringBuilder.append(count);
                count = 1;
                stringBuilder.append(chars[i]);
            }
        }
        //System.out.println(stringBuilder);
    }

    public static void removeDuplicates(String text) {
        Set<Character> characterSet = new HashSet<>();
        char[] ch = text.toCharArray();
        for (int i = 0; i < ch.length - 1; i++) {
            characterSet.add(ch[i]);
        }

        StringBuilder builder = new StringBuilder();
        for (Character c : characterSet) {
            builder.append(c);
        }
        System.out.println(builder);
    }

    public boolean isAnagram(String s, String t) {
        char[] ch1 = s.toCharArray();
        char[] ch2 = t.toCharArray();

        Arrays.sort(ch1);
        Arrays.sort(ch2);

        return Arrays.equals(ch1, ch2);
    }

    public static boolean firstNonRepeatingCharacter(String str) {
        Map<Character, Integer> map = new LinkedHashMap<>();
        for (char c : str.toCharArray()) {
            map.put(c, map.getOrDefault(c, 0) + 1);
        }

        for (char c : map.keySet()) {
            if (map.get(c) == 1) {
                System.out.println(c);
                break;
            }
        }
        return false;
    }

    public static boolean longestSubstring(String str) {
        Set<Character> characterSet = new HashSet<>();
        int left = 0, max = 0;

        for (int right = 0; right < str.length(); right++) {

            while (characterSet.contains(str.charAt(right)))
                characterSet.remove(str.charAt(left++));

            characterSet.add(str.charAt(right));
            max = Math.max(max, right - left + 1);
        }
        System.out.println(max);
        return false;
    }

    public static void main(String[] args) {
        String text = "abcabcbb";
        //firstNonRepeatingCharacter(text);
        longestSubstring(text);
    }

}
