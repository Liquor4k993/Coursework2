package com.example.exam.service;

import com.example.exam.model.Question;
import java.util.Set;

/**
 * Интерфейс сервиса для работы с вопросами
 * Определяет бизнес-логику для управления вопросами
 */
public interface QuestionService {

    /**
     * Добавляет вопрос по тексту вопроса и ответа
     * @param question текст вопроса
     * @param answer ответ на вопрос
     * @return созданный вопрос
     */
    Question add(String question, String answer);

    /**
     * Добавляет готовый объект вопроса
     * @param question объект вопроса
     * @return добавленный вопрос
     */
    Question add(Question question);

    /**
     * Удаляет вопрос
     * @param question вопрос для удаления
     * @return удаленный вопрос
     */
    Question remove(Question question);

    /**
     * Возвращает все вопросы
     * @return множество всех вопросов
     */
    Set<Question> getAll();

    /**
     * Возвращает случайный вопрос из хранилища
     * @return случайный вопрос или null, если хранилище пусто
     */
    Question getRandomQuestion();
}