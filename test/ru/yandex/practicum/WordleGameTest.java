package ru.yandex.practicum;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.PrintWriter;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

class WordleGameTest {

    private PrintWriter log;

    @BeforeEach
    void init() {
        log = new PrintWriter(System.out, true);
    }

    @Test
    void initialSteps() {
        WordleDictionary dict = new WordleDictionary(Arrays.asList("герой", "агент", "слово"));
        WordleGame game = new WordleGame("герой", dict, log);

        assertEquals(6, game.getSteps());
        assertFalse(game.isWinner());
        assertEquals("герой", game.getAnswer());
    }

    @Test
    void correctGuess() {
        WordleDictionary dict = new WordleDictionary(Arrays.asList("герой", "агент", "слово"));
        WordleGame game = new WordleGame("герой", dict, log);

        String result = game.isPlayerGuess("герой");

        assertEquals("+++++", result);
        assertTrue(game.isWinner());
        assertEquals(6, game.getSteps());
    }

    @Test
    void wrongGuessReducesSteps() {
        WordleDictionary dict = new WordleDictionary(Arrays.asList("герой", "агент", "слово"));
        WordleGame game = new WordleGame("герой", dict, log);

        String result = game.isPlayerGuess("агент");

        assertEquals("-^^--", result);
        assertFalse(game.isWinner());
        assertEquals(5, game.getSteps());
    }

    @Test
    void hintReturnsWord() {
        WordleDictionary dict = new WordleDictionary(Arrays.asList("герой", "агент", "слово"));
        WordleGame game = new WordleGame("герой", dict, log);

        String hint = game.getHint();
        assertNotNull(hint);
        assertTrue(dict.containsWord(hint));
    }

    @Test
    void hintFiltersNoLetters() {
        WordleDictionary dict = new WordleDictionary(Arrays.asList("герой", "банан"));
        WordleGame game = new WordleGame("герой", dict, log);

        game.isPlayerGuess("банан");

        String hint = game.getHint();
        assertNotEquals("банан", hint);
    }

    @Test
    void hintFiltersByCorrectPositions() {
        WordleDictionary dict = new WordleDictionary(Arrays.asList("герой", "гонец", "агент"));
        WordleGame game = new WordleGame("герой", dict, log);

        game.isPlayerGuess("гонец");

        String hint = game.getHint();
        assertNotNull(hint);
        assertEquals('г', hint.charAt(0));
    }

    @Test
    void hintReturnsNullWhenNoCandidates() {
        WordleDictionary dict = new WordleDictionary(Arrays.asList("герой"));
        WordleGame game = new WordleGame("герой", dict, log);

        game.isPlayerGuess("герой");

        String hint = game.getHint();
        assertNull(hint);
    }

}
