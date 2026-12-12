package com.gohji;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.*;

public class WordChoice {
    private static final Random random = new Random();

    public static String getRandomWord(String filePath) {
        List<String> words = readFile(filePath);
        String randomWord;
        int index = random.nextInt(words.size());
        randomWord = words.get(index);
        return randomWord;
    }

    private static List<String> readFile(String filePath) {
        List<String> words = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String word;
            while ((word = reader.readLine()) != null) {
                words.add(word.toLowerCase());
            }
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
        return words;
    }
}
