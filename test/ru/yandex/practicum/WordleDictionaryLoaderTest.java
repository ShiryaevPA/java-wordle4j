package ru.yandex.practicum;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.io.PrintWriter;

import static org.junit.jupiter.api.Assertions.*;

class WordleDictionaryLoaderTest {

    private static final String TEST_DICT = "test/test_dictionary.txt";
    private static final String TEST_DICT_SHORT = "test/test_dictionary_short.txt";

    private PrintWriter log;

    @BeforeEach
    void init() {
        log = new PrintWriter(System.out, true);
    }

    @Test
    void loadsWords() throws IOException {
        WordleDictionaryLoader loader = new WordleDictionaryLoader(log);
        WordleDictionary dict = loader.load(TEST_DICT);

        assertEquals(3, dict.size());
        assertTrue(dict.containsWord("герой"));
        assertTrue(dict.containsWord("агент"));
        assertTrue(dict.containsWord("слово"));
    }

    @Test
    void filtersNonFiveLetterWords() throws IOException {
        WordleDictionaryLoader loader = new WordleDictionaryLoader(log);
        WordleDictionary dict = loader.load(TEST_DICT);

        assertEquals(3, dict.size());
        assertFalse(dict.containsWord("привет"));
        assertFalse(dict.containsWord("кот"));
    }

    @Test
    void throwsOnEmptyResult() {
        WordleDictionaryLoader loader = new WordleDictionaryLoader(log);

        assertThrows(IOException.class, () -> loader.load(TEST_DICT_SHORT));
    }

    @Test
    void throwsOnMissingFile() {
        WordleDictionaryLoader loader = new WordleDictionaryLoader(log);

        assertThrows(IOException.class, () -> loader.load("nonexistent_file.txt"));
    }
}
