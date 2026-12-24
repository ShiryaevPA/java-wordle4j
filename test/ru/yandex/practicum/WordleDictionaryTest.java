package ru.yandex.practicum;

import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class WordleDictionaryTest {

    @Test
    void containsWord() {
        List<String> words = Arrays.asList("герой", "агент", "слово");
        WordleDictionary dict = new WordleDictionary(words);

        assertTrue(dict.containsWord("герой"));
        assertTrue(dict.containsWord("агент"));
        assertFalse(dict.containsWord("банан"));
    }

    @Test
    void size() {
        List<String> words = Arrays.asList("герой", "агент", "слово");
        WordleDictionary dict = new WordleDictionary(words);

        assertEquals(3, dict.size());
    }

    @Test
    void getWord() {
        List<String> words = Arrays.asList("герой", "агент", "слово");
        WordleDictionary dict = new WordleDictionary(words);

        assertEquals("герой", dict.getWord(0));
        assertEquals("агент", dict.getWord(1));
    }

    @Test
    void compareAllCorrect() {
        assertEquals("+++++", WordleDictionary.compareWords("герой", "герой"));
    }

    @Test
    void compareAllWrong() {
        assertEquals("-----", WordleDictionary.compareWords("банан", "герой"));
    }

    @Test
    void compareMixed() {
        assertEquals("+^-^-", WordleDictionary.compareWords("гонец", "герой"));
    }

}
