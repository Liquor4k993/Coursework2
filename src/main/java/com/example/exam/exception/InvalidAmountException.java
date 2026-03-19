package com.example.exam.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

/**
 * Исключение, которое выбрасывается, когда запрошено больше вопросов, чем доступно
 * Аннотация @ResponseStatus автоматически возвращает HTTP статус 400 BAD_REQUEST
 */
@ResponseStatus(HttpStatus.BAD_REQUEST)
public class InvalidAmountException extends RuntimeException {

    /**
     * Конструктор с сообщением об ошибке
     * @param message детальное описание ошибки
     */
    public InvalidAmountException(String message) {
        super(message);
    }

    /**
     * Конструктор с сообщением и причиной
     * @param message детальное описание ошибки
     * @param cause причина исключения
     */
    public InvalidAmountException(String message, Throwable cause) {
        super(message, cause);
    }
}