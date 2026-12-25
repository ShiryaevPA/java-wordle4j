package ru.yandex.practicum.exception;

public class WordNotFoundException extends Exception {
    public WordNotFoundException(String message) {
        super(message);
    }
}
