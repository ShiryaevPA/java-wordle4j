package ru.yandex.practicum;

import java.util.ArrayList;
import java.util.List;

public class WordleDictionary {

    private final List<String> words;

    public WordleDictionary(List<String> words) {
        this.words = new ArrayList<>(words);
    }

    public List<String> getWords() {
        return new ArrayList<>(words);
    }

    public int size() {
        return words.size();
    }

    public String getWord(int index) {
        return words.get(index);
    }

    public boolean containsWord(String word) {
        return words.contains(word);
    }

    public static String compareWords(String userWord, String answer) {
        StringBuilder result = new StringBuilder("-----");
        boolean[] answerUsed = new boolean[5];

        for (int i = 0; i < 5; i++) {
            if (userWord.charAt(i) == answer.charAt(i)) {
                result.setCharAt(i, '+');
                answerUsed[i] = true;
            }
        }

        for (int i = 0; i < 5; i++) {
            if (result.charAt(i) == '+') {
                continue;
            }
            char ch = userWord.charAt(i);
            boolean found = false;
            for (int j = 0; j < 5; j++) {
                if (!answerUsed[j] && answer.charAt(j) == ch) {
                    found = true;
                    answerUsed[j] = true;
                    break;
                }
            }
            if (found) {
                result.setCharAt(i, '^');
            }
        }

        return result.toString();
    }
}
