package com.example.exam.service;

import com.example.exam.model.Question;
import java.util.Collection;

/**
 * Интерфейс сервиса для формирования экзаменационных билетов
 * Отвечает за сборку случайных вопросов из разных предметов
 */
public interface ExaminerService {

    /**
     * Возвращает коллекцию случайных вопросов для экзамена
     * @param amount количество запрашиваемых вопросов
     * @return коллекция уникальных случайных вопросов
     * @throws com.example.exam.exception.InvalidAmountException если amount больше доступных вопросов
     */
    Collection<Question> getQuestions(int amount);
}