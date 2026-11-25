package com.gohji;

import java.util.ArrayList;
import java.util.List;

public class Mask {
    public static List<Character> createMask(String randomWord) {
        List<Character> mask = new ArrayList<>();
        for (int i = 0; i < randomWord.length(); i++) {
            mask.add('*');
        }
        return mask;
    }

    public static void openingMask(int characterPlace, String word, List<Character> mask) {
        mask.set(characterPlace, word.charAt(characterPlace));
    }

    public static void printMask(List<Character> mask) {
        System.out.print("Загаданное слово: ");
        for (int i = 0; i < mask.size(); i++) {
            System.out.print(mask.get(i));
        }
        System.out.println();
    }
}
