package com.example.lab_2;

public class WordsCounter {
    public static int countWords(String input) {
        if (input == null || input.isEmpty()) return 0;
        String[] words = input.trim().split("[\\s,\\.]+");
        return words.length;
    }
}
