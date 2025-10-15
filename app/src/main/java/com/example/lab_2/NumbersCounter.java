package com.example.lab_2;
import java.util.regex.*;

public class NumbersCounter {
    public static int countNumbers(String input) {
        if (input == null || input.isEmpty()) return 0;
        Matcher matcher = Pattern.compile("\\d+").matcher(input);
        int count = 0;
        while (matcher.find()) count++;
        return count;
    }
}
