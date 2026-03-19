package com.example.exam.service;

import com.example.exam.model.Question;
import java.util.Collection;

/**
 * Интерфейс сервиса для формирования экзаменационных билетов
 */
public interface ExaminerService {

    /**
     * Возвращает коллекцию случайных вопросов для экзамена
     */
    Collection<Question> getQuestions(int amount);
}