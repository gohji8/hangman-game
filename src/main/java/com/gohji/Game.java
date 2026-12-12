package com.gohji;

import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Game {
    private static final String START = "1";
    private static final String EXIT = "2";
    private static final String MENU = """
               HANGMAN
            =================
            for start press '%s'
            for exit press '%s'
            """.formatted(START, EXIT);
    private static final String LETTER_REGEX = "[а-яё]";
    private static final Pattern LETTER_PATTERN = Pattern.compile(LETTER_REGEX);
    private static final Scanner scanner = new Scanner(System.in);
    private static final Set<String> enteredLetters = new LinkedHashSet<>();
    private static int errorCount = 0;
    private static final int MAX_ERROR = 6;
    private static String word;

    public static void startGame() {
        System.out.print(MENU);
        while (true) {
            String choicePlayer = scanner.nextLine();
            if (choicePlayer.equals(START)) {
                startGameLoop();
                System.out.print(MENU);
            } else if (choicePlayer.equals(EXIT)) {
                System.out.println("bye!");
                break;
            } else {
                System.out.print(MENU);
            }
        }
    }

    private static void startGameLoop() {
        errorCount = 0;
        word = WordChoice.getRandomWord("src\\main\\resources\\words.txt");
        List<Character> mask = Mask.createMask(word);

        do {
            HangmanRender.render(errorCount);
            Mask.printMask(mask);
            printGameState();
            String inputLetter = readValidLetter();

            if (enteredLetters.contains(inputLetter)) {
                System.out.println("буква уже вводилась");
            } else if (checkPresenceLetterInWord(inputLetter, word)) {
                System.out.println("верно!");
                enteredLetters.add(inputLetter);
                Mask.openMask(inputLetter, word, mask);
            } else {
                errorCount++;
                enteredLetters.add(inputLetter);
                System.out.println("увы, такой буквы нет");
            }
        } while (!isGameOver(mask));
        finishGame(mask);
    }


    private static void finishGame(List<Character> mask) {
        if (isWin(mask)) {
            System.out.println("ты победил! это " + word);
        } else {
            HangmanRender.render(errorCount);
            System.out.println("проиграл! Было загадано слово: " + word);
        }
        System.out.println();
        enteredLetters.clear();
    }

    private static String readValidLetter() {
        String inputLetter = scanner.nextLine().toLowerCase().trim();
        Matcher matcher = LETTER_PATTERN.matcher(inputLetter);

        while (!matcher.matches()) {
            System.out.print("ввести можно только одну русскую букву: ");
            inputLetter = scanner.nextLine().toLowerCase().trim();
            matcher = LETTER_PATTERN.matcher(inputLetter);
        }
        System.out.println();
        return inputLetter;
    }

    private static boolean checkPresenceLetterInWord(String inputCharacter, String word) {
        for (int i = 0; i < word.length(); i++) {
            if (word.charAt(i) == inputCharacter.charAt(0)) {
                return true;
            }
        }
        return false;
    }

    private static void printGameState() {
        System.out.println("введённые буквы: " + enteredLetters);
        System.out.println("количество ошибок: " + errorCount);
        System.out.print("введите букву: ");
    }

    private static boolean isGameOver(List<Character> mask) {
        return isWin(mask) || isLose();
    }

    private static boolean isWin(List<Character> mask) {
        return  !mask.contains(Mask.MASK_SYMBOL);
    }

    private static boolean isLose() {
        return errorCount >= MAX_ERROR;
    }
}
