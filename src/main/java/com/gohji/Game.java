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
    private static Scanner scanner = new Scanner(System.in);
    private static Set<String> enteredCharacter = new LinkedHashSet<>();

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
        char[] word = ChoiceOfWords.returnRandomWord().toCharArray();
        char[] mask = Mask.createMask(word);

        do {
            HangmanRender.render(errorCount);
            Mask.printMask(mask);
            System.out.print("введённые буквы: ");
            System.out.println(enteredCharacter);
            System.out.printf("количество ошибок: %d", errorCount);
            System.out.println();
            String inputCharacter = inputtingCharacter().toLowerCase();

            if (enteredCharacter.contains(inputCharacter)) {
                System.out.println("буква уже вводилась");
            } else if (checkingInputtedCharacter(inputCharacter, word, mask)) {
                System.out.println("верно!");
                if (!(Arrays.toString(mask).contains("*"))) {
                    System.out.print("ты победил! это ");
                    System.out.println(word);
                    System.out.println();
                    enteredCharacter.clear();
                    return;
                }
            } else {
                errorCount++;
                enteredCharacter.add(inputCharacter);
                System.out.println("увы, такой буквы нет");
            }
        } while (errorCount < 6);
        {
            HangmanRender.render(errorCount);
            System.out.print("проиграл! Было загадано слово: ");
            System.out.println(word);
            System.out.println();
            enteredCharacter.clear();
        }
    }


    private static String inputtingCharacter() { //todo добавить проверку на ввод русских букв и отсутсвие чисел
        System.out.print("введите букву: ");
        String inputCharacter = scanner.nextLine();
        String regex = "[а-яА-я]";
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(inputCharacter);

        while (true) {
            if (inputCharacter.length() == 1 && matcher.find()) {
                break;
            } else if (inputCharacter.isBlank() || !matcher.find()){
                System.out.print("введите русскую букву: ");
                inputCharacter = scanner.nextLine();
                matcher = pattern.matcher(inputCharacter);
            }
            else {
                System.out.print("ввести можно только одну букву: ");
                inputCharacter = scanner.nextLine();
                matcher = pattern.matcher(inputCharacter);
            }
        }
        System.out.println();
        return inputCharacter;
    }

    private static boolean checkingInputtedCharacter(String inputCharacter, char[] arrayLetters, char[] arrayMask) {
        boolean check = false;
        for (int i = 0; i < arrayLetters.length; i++) {
            if (Character.toLowerCase(arrayLetters[i]) == Character.toLowerCase(inputCharacter.charAt(0))) {
                Mask.openingMask(i, arrayLetters, arrayMask);
                check = true;
                enteredCharacter.add(inputCharacter);
            }
        }
        return check;
    }
}
