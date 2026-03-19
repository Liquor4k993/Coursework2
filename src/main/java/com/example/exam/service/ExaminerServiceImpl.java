package com.example.exam.service;

import com.example.exam.exception.InvalidAmountException;
import com.example.exam.model.Question;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import java.util.*;

/**
 * Реализация сервиса для формирования экзаменационных билетов
 */
@Service
public class ExaminerServiceImpl implements ExaminerService {

    // Используем квалификаторы для внедрения конкретных сервисов
    private final QuestionService javaQuestionService;
    private final QuestionService mathQuestionService;

    // Генератор случайных чисел для выбора сервиса
    private final Random random = new Random();

    /**
     * Конструктор с внедрением обоих сервисов вопросов
     */
    public ExaminerServiceImpl(
            @Qualifier("javaQuestionService") QuestionService javaQuestionService,
            @Qualifier("mathQuestionService") QuestionService mathQuestionService) {
        this.javaQuestionService = javaQuestionService;
        this.mathQuestionService = mathQuestionService;
    }

    @Override
    public Collection<Question> getQuestions(int amount) {
        // Собираем все доступные вопросы из всех предметов
        Set<Question> allQuestions = new HashSet<>();
        allQuestions.addAll(javaQuestionService.getAll());
        allQuestions.addAll(mathQuestionService.getAll());

        // Проверяем, достаточно ли вопросов
        if (amount > allQuestions.size()) {
            throw new InvalidAmountException(
                    String.format("Запрошено %d вопросов, но доступно только %d",
                            amount, allQuestions.size())
            );
        }

        // Если запрошено 0 вопросов, возвращаем пустую коллекцию
        if (amount == 0) {
            return new HashSet<>();
        }

        // Набираем уникальные случайные вопросы
        Set<Question> result = new HashSet<>();

        while (result.size() < amount) {
            // Получаем случайный вопрос из случайного сервиса
            Question randomQuestion = getRandomQuestionFromRandomService();
            if (randomQuestion != null) {
                result.add(randomQuestion);  // Set автоматически исключит дубликаты
            }
        }

        return result;
    }

    /**
     * Вспомогательный метод для получения случайного вопроса из случайного сервиса
     */
    private Question getRandomQuestionFromRandomService() {
        // Случайно выбираем, из какого сервиса взять вопрос
        if (random.nextBoolean()) {
            Question javaQuestion = javaQuestionService.getRandomQuestion();
            if (javaQuestion != null) {
                return javaQuestion;
            }
        }
        return mathQuestionService.getRandomQuestion();
    }
}