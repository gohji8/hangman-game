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
    private static String inputtedLetter;

    public static void startGame() {
        System.out.print(MENU);

        while (true) {
            String choicePlayer = scanner.nextLine();
            if (choicePlayer.equals(START)) {
                startGameLoop();
                System.out.print(MENU_ERROR);
            } else if (choicePlayer.equals(EXIT)) {
                System.out.println("bye!");
                break;
            } else {
                System.out.print(MENU_ERROR);
            }
        }
    }

    private static void startGameLoop() {
        errorCount = 0;
        word = WordChoice.getRandomWord();
        List<Character> mask = Mask.createMask(word);

        do {
            HangmanRender.render(errorCount);
            Mask.printMask(mask);
            printGameState();
            inputtedLetter = scanner.nextLine().toLowerCase().trim();
            chekInputCharacter(inputtedLetter);

            if (enteredCharacters.contains(inputtedLetter)) {
                System.out.println("буква уже вводилась");
            } else if (chekPresenceLetterInWord(inputtedLetter, word)) {
                System.out.println("верно!");
                enteredCharacters.add(inputtedLetter);
                Mask.openMask(inputtedLetter, word, mask);
                if (!(mask.contains('*'))) {
                    System.out.printf("ты победил! это %s", word);
                    System.out.println();
                    enteredCharacters.clear();
                    return;
                }
            } else {
                errorCount++;
                enteredCharacters.add(inputtedLetter);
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

    private static void chekInputCharacter(String inputLetter) {
        String regex = "[а-яё]";
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(inputLetter);

        while (!matcher.matches()) {
            System.out.print("ввести можно только одну русскую букву: ");
            inputLetter = scanner.nextLine().toLowerCase().trim();
            matcher = pattern.matcher(inputLetter);
        }
        inputtedLetter = inputLetter;
        System.out.println();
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

    private static void printGameState(){
        System.out.printf("введённые буквы: %s", enteredCharacters);
        System.out.println();
        System.out.printf("количество ошибок: %d", errorCount);
        System.out.println();
        System.out.print("введите букву: ");
    }
}
