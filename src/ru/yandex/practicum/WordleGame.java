package ru.yandex.practicum;

import ru.yandex.practicum.exception.WordNotFoundException;

import java.io.PrintWriter;
import java.util.*;

public class WordleGame {

    private static final int MAX_STEPS = 6;

    private final String answer;
    private final WordleDictionary dictionary;
    private final PrintWriter log;
    private final Random random;
    private int steps;

    private final Map<Integer, Character> correctPositions = new HashMap<>();
    private final Map<Character, Set<Integer>> wrongPositions = new HashMap<>();
    private final Set<Character> noLetters = new HashSet<>();
    private final Set<String> guessedWords = new HashSet<>();
    private final Set<String> hintedWords = new HashSet<>();
    private final LinkedHashMap<Character, Integer> allLetters = new LinkedHashMap<>();
    private boolean winner = false;

    public WordleGame(WordleDictionary dictionary, PrintWriter log) {
        this.dictionary = dictionary;
        this.log = log;
        this.random = new Random();
        this.steps = MAX_STEPS;
        this.answer = dictionary.getWord(this.random.nextInt(dictionary.size()));
        log.println("Загадано слово: " + this.answer);
    }

    //Для тестов
    public WordleGame(String answer, WordleDictionary dictionary, PrintWriter log) {
        this.answer = answer;
        this.dictionary = dictionary;
        this.log = log;
        this.random = new Random();
        this.steps = MAX_STEPS;
        log.println("Загадано слово: " + this.answer);
    }

    public String getAnswer() {
        return answer;
    }

    public int getSteps() {
        return steps;
    }

    public boolean isWinner() {
        return winner;
    }

    public String isPlayerGuess(String word) {
        String result = WordleDictionary.compareWords(word, answer);
        guessedWords.add(word);
        log.println("Слово введённое игроком: " + word + ", результат: " + result);

        for (int i = 0; i < 5; i++) {
            char ch = word.charAt(i);
            allLetters.put(ch, allLetters.getOrDefault(ch, 0) + 1);
            if (result.charAt(i) == '+') {
                correctPositions.put(i, ch);
            } else if (result.charAt(i) == '^') {
                wrongPositions.computeIfAbsent(ch, k -> new HashSet<>()).add(i);
            } else {
                noLetters.add(ch);
            }
        }

        if (word.equals(answer)) {
            winner = true;
            log.println("Ты угадал слово!");
        } else {
            steps--;
            log.println("Осталось шагов: " + steps);
        }

        return result;
    }

    public String getHint() {
        log.println("Запрос подсказки. Известные буквы: " + correctPositions
                + ", отсутствующие: " + noLetters);

        List<String> candidates = new ArrayList<>();
        for (String word : dictionary.getWords()) {
            if (guessedWords.contains(word) || hintedWords.contains(word)) {
                continue;
            }

            boolean valid = true;

            for (char ch : noLetters) {
                if (word.indexOf(ch) >= 0) {
                    valid = false;
                    break;
                }
            }
            if (!valid) {
                continue;
            }

            for (Map.Entry<Integer, Character> entry : correctPositions.entrySet()) {
                if (word.charAt(entry.getKey()) != entry.getValue()) {
                    valid = false;
                    break;
                }
            }
            if (!valid) {
                continue;
            }

            for (Map.Entry<Character, Set<Integer>> entry : wrongPositions.entrySet()) {
                char letter = entry.getKey();
                for (int pos : entry.getValue()) {
                    if (word.charAt(pos) == letter) {
                        valid = false;
                        break;
                    }
                }
                if (!valid) {
                    break;
                }
            }

            if (valid) {
                candidates.add(word);
            }
        }

        if (candidates.isEmpty()) {
            log.println("Подсказка не найдена");
            return null;
        }

        List<String> bestCandidates = createBestCandidates(candidates);

        String hint = bestCandidates.get(random.nextInt(bestCandidates.size()));
        hintedWords.add(hint);
        for (int i = 0; i < hint.length(); i++) {
            char ch = hint.charAt(i);
            allLetters.put(ch, allLetters.getOrDefault(ch, 0) + 1);
        }
        log.println("Подсказка: " + hint);
        return hint;
    }

    public void validateWord(String word) throws WordNotFoundException {
        if (!dictionary.containsWord(word)) {
            throw new WordNotFoundException("Слово " + word + " в словаре не найдено");
        }
    }

    private List<String> createBestCandidates(List<String> candidates) {
        List<String> bestCandidates = new ArrayList<>();
        int maxNewLetters = -1;

        for (String word : candidates) {
            int newLetters = 0;
            for (int i = 0; i < word.length(); i++) {
                if (!allLetters.containsKey(word.charAt(i))) {
                    newLetters++;
                }
            }
            if (newLetters > maxNewLetters) {
                maxNewLetters = newLetters;
                bestCandidates.clear();
            }
            if (newLetters == maxNewLetters) {
                bestCandidates.add(word);
            }
        }
        return bestCandidates;
    }
}
