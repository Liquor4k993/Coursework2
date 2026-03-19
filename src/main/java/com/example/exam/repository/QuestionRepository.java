package com.example.exam.repository;

import com.example.exam.model.Question;
import java.util.Set;

/**
 * Интерфейс репозитория для хранения вопросов
 * Определяет базовые операции для работы с хранилищем вопросов
 */
public interface QuestionRepository {

    /**
     * Добавляет вопрос в хранилище
     * @param question вопрос для добавления
     * @return добавленный вопрос
     */
    Question add(Question question);

    /**
     * Удаляет вопрос из хранилища
     * @param question вопрос для удаления
     * @return удаленный вопрос или null, если вопрос не найден
     */
    Question remove(Question question);

    /**
     * Возвращает все вопросы из хранилища
     * @return неизменяемое множество всех вопросов
     */
    Set<Question> getAll();
}