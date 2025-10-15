package com.example.lab_2;

public class SentencesCounter {
    public static int countSentences(String input) {
        if (input == null || input.isEmpty()) return 0;
        return input.trim().split("[.!?]+").length;
    }
}
