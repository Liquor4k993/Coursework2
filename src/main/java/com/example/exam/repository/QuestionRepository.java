package com.example.exam.repository;

import com.example.exam.model.Question;
import java.util.Set;

/**
 * Интерфейс репозитория для хранения вопросов
 */
public interface QuestionRepository {

    /**
     * Добавляет вопрос в хранилище
     */
    Question add(Question question);

    /**
     * Удаляет вопрос из хранилища
     */
    Question remove(Question question);

    /**
     * Возвращает все вопросы из хранилища
     */
    Set<Question> getAll();
}