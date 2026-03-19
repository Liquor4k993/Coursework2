package com.example.exam.service;

import com.example.exam.model.Question;
import java.util.Set;

/**
 * Интерфейс сервиса для работы с вопросами
 */
public interface QuestionService {

    /**
     * Добавляет вопрос по тексту вопроса и ответа
     */
    Question add(String question, String answer);

    /**
     * Добавляет готовый объект вопроса
     */
    Question add(Question question);

    /**
     * Удаляет вопрос
     */
    Question remove(Question question);

    /**
     * Возвращает все вопросы
     */
    Set<Question> getAll();

    /**
     * Возвращает случайный вопрос из хранилища
     */
    Question getRandomQuestion();
}