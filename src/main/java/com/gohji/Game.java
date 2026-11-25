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
            """;
    private static final Scanner scanner = new Scanner(System.in);
    private static final Set<String> enteredCharacters = new LinkedHashSet<>();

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
        int errorCount = 0;
        String word = ChoiceOfWords.returnRandomWord();
        List<Character> mask = Mask.createMask(word);

        do {
            HangmanRender.render(errorCount);
            Mask.printMask(mask);
            System.out.print("введённые буквы: ");
            System.out.println(enteredCharacters);
            System.out.printf("количество ошибок: %d", errorCount);
            System.out.println();
            String enteredLetter = inputtingCharacter();

            if (enteredCharacters.contains(enteredLetter)) {
                System.out.println("буква уже вводилась");
            } else if (checkingInputtedCharacter(enteredLetter, word, mask)) {
                System.out.println("верно!");
                if (!(mask.contains('*'))) {
                    System.out.print("ты победил! это ");
                    System.out.println(word);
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
            HangmanRender.render(errorCount);
            System.out.print("проиграл! Было загадано слово: ");
            System.out.println(word);
            System.out.println();
            enteredCharacters.clear();
        }
    }


    private static String inputtingCharacter() {
        System.out.print("введите букву: ");
        String inputCharacter = scanner.nextLine().toLowerCase().trim();
        String regex = "[а-яё]";
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(inputCharacter);

        while (true) {
            if (matcher.matches()) {
                break;
            } else {
                System.out.print("ввести можно только одну русскую букву: ");
                inputCharacter = scanner.nextLine();
                matcher = pattern.matcher(inputCharacter);
            }
        }
        System.out.println();
        return inputCharacter;
    }

    private static boolean checkingInputtedCharacter(String inputCharacter, String word, List<Character> mask) {
        boolean check = false;
        for (int i = 0; i < word.length(); i++) {
            if (word.charAt(i) == inputCharacter.charAt(0)) {
                Mask.openingMask(i, word, mask);
                check = true;
                enteredCharacters.add(inputCharacter);
            }
        }
        return check;
    }
}
