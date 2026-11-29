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
            for start press 1
            for exit press 2
            """;
    private static final String MENU_ERROR = """
            for start press 1
            for exit press 2
            """; //todo сомнительный нейминг
    private static final Scanner scanner = new Scanner(System.in);
    private static final Set<String> enteredCharacters = new LinkedHashSet<>();
    private static int errorCount = 0;
    private static String word = "";

    public static void startGame() {
        System.out.print(MENU);
        while (true) {
            String choicePlayer = scanner.nextLine();
            if (choicePlayer.equals(START)) {
                gameLoop();
                System.out.print(MENU_ERROR);
            } else if (choicePlayer.equals(EXIT)) {
                System.out.println("bye!");
                break;
            } else {
                System.out.print(MENU_ERROR);
            }
        }
    }

    private static void gameLoop() {
        errorCount = 0;
        word = WordChoice.getRandomWord();
        List<Character> mask = Mask.createMask(word);

        do {
            HangmanRender.render(errorCount);
            Mask.printMask(mask);
            System.out.printf("введённые буквы: %s", enteredCharacters);
            System.out.println();
            System.out.printf("количество ошибок: %d", errorCount);
            System.out.println();
            System.out.print("введите букву: ");
            String enteredLetter = chekInputCharacter();

            if (enteredCharacters.contains(enteredLetter)) {
                System.out.println("буква уже вводилась");
            } else if (chekPresenceLetterInWord(enteredLetter, word)) {
                System.out.println("верно!");
                enteredCharacters.add(enteredLetter);
                Mask.openMask(enteredLetter, word, mask);
                if (!(mask.contains('*'))) {
                    System.out.printf("ты победил! это %s", word);
                    System.out.println();
                    enteredCharacters.clear();
                    return;
                }
            } else {
                errorCount++;
                enteredCharacters.add(enteredLetter);
                System.out.println("увы, такой буквы нет");
            }
        } while (errorCount < 6);
        {
            gameOver();
        }
    }

    private static void gameOver() {
        HangmanRender.render(errorCount);
        System.out.printf("проиграл! Было загадано слово: %s", word);
        System.out.println();
        enteredCharacters.clear();
    }

    private static String chekInputCharacter() {
        String regex = "[а-яё]";
        Pattern pattern = Pattern.compile(regex);
        String inputCharacter = scanner.nextLine().toLowerCase().trim();
        Matcher matcher = pattern.matcher(inputCharacter);

        while (!matcher.matches()) {
            System.out.print("ввести можно только одну русскую букву: ");
            inputCharacter = scanner.nextLine();
            matcher = pattern.matcher(inputCharacter);
        }
        System.out.println();
        return inputCharacter;
    }

    private static boolean chekPresenceLetterInWord(String inputCharacter, String word) {
        boolean check = false;
        for (int i = 0; i < word.length(); i++) {
            if (word.charAt(i) == inputCharacter.charAt(0)) {
                check = true;
                break;
            }
        }
        return check;
    }
}
