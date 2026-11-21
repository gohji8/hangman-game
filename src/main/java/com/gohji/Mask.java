package com.gohji;

public class Mask {
    public static char[] createMask(char[] arrayLetters) {
        char[] arrayMask = new char[arrayLetters.length];
        for (int i = 0; i < arrayLetters.length; i++) {
            arrayMask[i] = '*';
        }
        return arrayMask;
    }



    public static void openingMask(int characterPlace, char[] arrayLetters, char[] arrayMask) {
        arrayMask[characterPlace] = arrayLetters[characterPlace];
    }

    public static void printMask(char[] arrayMask) {
        System.out.print("Загаданное слово: ");
        System.out.println(arrayMask);
    }
}
