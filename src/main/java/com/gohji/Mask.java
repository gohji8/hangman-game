package com.gohji;

import java.util.ArrayList;
import java.util.List;

public class Mask {
    public static final char MASK_SYMBOL = '*';

    public static List<Character> createMask(String randomWord) {
        List<Character> mask = new ArrayList<>();
        for (int i = 0; i < randomWord.length(); i++) {
            mask.add(MASK_SYMBOL);
        }
        return mask;
    }

    public static void openMask(String inputLetter, String word, List<Character> mask) {
        for (int i = 0; i < word.length(); i++) {
            if (word.charAt(i) == inputLetter.charAt(0)) {
                mask.set(i, word.charAt(i));
            }
        }
    }

    public static void printMask(List<Character> mask) {
        System.out.print("Загаданное слово: ");
        for (Character character : mask) {
            System.out.print(character);
        }
        System.out.println();
    }
}
