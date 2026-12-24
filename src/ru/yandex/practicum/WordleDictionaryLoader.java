package ru.yandex.practicum;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class WordleDictionaryLoader {

    private final PrintWriter log;

    public WordleDictionaryLoader(PrintWriter log) {
        this.log = log;
    }

    public WordleDictionary load(String fileName) throws IOException {
        log.println("Загрузка словаря из файла: " + fileName);
        List<String> words = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(fileName, StandardCharsets.UTF_8))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String resultWord = line.toLowerCase().replace("ё", "е").trim();
                if (resultWord.length() == 5) {
                    words.add(resultWord);
                }
            }
        }

        if (words.isEmpty()) {
            throw new IOException("Слов подходящих под условия в словаре: " + fileName + " нет!");
        }

        log.println("Загружено слов: " + words.size());
        return new WordleDictionary(words);
    }
}
