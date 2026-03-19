package com.example.exam.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

/**
 * Исключение
 */
@ResponseStatus(HttpStatus.BAD_REQUEST)
public class InvalidAmountException extends RuntimeException {

    /**
     * Конструктор с сообщением об ошибке
     */
    public InvalidAmountException(String message) {
        super(message);
    }

    /**
     * Конструктор с сообщением и причиной
     */
    public InvalidAmountException(String message, Throwable cause) {
        super(message, cause);
    }
}