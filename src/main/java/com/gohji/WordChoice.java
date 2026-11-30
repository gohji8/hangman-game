package com.gohji;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.*;

public class WordChoice {
    private static final List<String> words = new ArrayList<>();
    private static final Random random = new Random();

    public static void readFile() {
        try (BufferedReader reader = new BufferedReader(new FileReader("src\\main\\resources\\words.txt"))) {
            String word;
            while ((word = reader.readLine()) != null) {
                words.add(word.toLowerCase());
            }
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }

    public static String getRandomWord() {
        String randomWord;
        int index = random.nextInt(words.size());
        randomWord = words.get(index);
        return randomWord;
    }
}
