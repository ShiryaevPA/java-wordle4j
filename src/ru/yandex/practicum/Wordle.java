package ru.yandex.practicum;

import ru.yandex.practicum.exception.WordNotFoundException;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class Wordle {

    //ааа, вот для чего нужны ревьюеры, я в начале обещал себе не оставлять никогда магических чисел
    private static final int WORD_LENGTH = 5;

    public static void main(String[] args) {
        try (PrintWriter log = new PrintWriter(new FileWriter("game.log", StandardCharsets.UTF_8), true)) {
            log.println("Запуск игры");

            WordleDictionaryLoader loader = new WordleDictionaryLoader(log);
            WordleDictionary dictionary = loader.load("words_ru.txt");
            log.println("Словарь загружен, размер: " + dictionary.size());

            WordleGame game = new WordleGame(dictionary, log);

            Scanner scanner = new Scanner(System.in);
            System.out.println("=== Добро пожаловать в игру!!! ===");
            System.out.println("Введите слово из 5 букв. Для подсказки нажмите Enter.");

            while (game.getSteps() > 0 && !game.isWinner()) {
                System.out.print("Введите ваше слово (осталось попыток: " + game.getSteps() + "): ");
                String input = scanner.nextLine().trim();

                if (input.isEmpty()) {
                    String hint = game.getHint();
                    if (hint != null) {
                        System.out.println("Подсказка: " + hint);
                    } else {
                        System.out.println("Подсказок больше нет.");
                    }
                    continue;
                }

                if (input.length() != WORD_LENGTH) {
                    System.out.println("Слово должно содержать ровно 5 букв.");
                    continue;
                }

                boolean isRussianLetter = true;
                for (int i = 0; i < input.length(); i++) {
                    char c = Character.toLowerCase(input.charAt(i));
                    if (c < 'а' || c > 'я') {
                        if (c != 'ё') {
                            isRussianLetter = false;
                            break;
                        }
                    }
                }
                if (!isRussianLetter) {
                    System.out.println("Слово должно содержать только русские буквы.");
                    continue;
                }

                String normWord = input.toLowerCase().replace('ё', 'е');

                try {
                    game.validateWord(normWord);
                } catch (WordNotFoundException e) {
                    System.out.println(e.getMessage());
                    log.println(e.getMessage());
                    continue;
                }

                String result = game.isPlayerGuess(normWord);
                System.out.println(normWord);
                System.out.println(result);

                if (game.isWinner()) {
                    System.out.println("Поздравляем! Вы угадали слово!");
                } else if (game.getSteps() == 0) {
                    System.out.println("Попытки закончились. Загаданное слово: " + game.getAnswer());
                }
            }

            log.println("Игра завершена.");
            scanner.close();

        } catch (IOException e) {
            System.err.println("Ошибка работы с файлами: " + e.getMessage());
        }
    }
}
