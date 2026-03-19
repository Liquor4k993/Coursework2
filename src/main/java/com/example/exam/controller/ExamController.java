package com.example.exam.controller;

import com.example.exam.model.Question;
import com.example.exam.service.ExaminerService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.Collection;

/**
 * REST контроллер для получения экзаменационных билетов
 * Формирует случайные наборы вопросов
 */
@RestController
@RequestMapping("/exam")
public class ExamController {

    private final ExaminerService examinerService;

    /**
     * Конструктор с внедрением сервиса экзаменатора
     * @param examinerService сервис для формирования билетов
     */
    public ExamController(ExaminerService examinerService) {
        this.examinerService = examinerService;
    }

    /**
     * Получение случайных вопросов для экзамена
     * HTTP метод: GET
     * Пример: /exam/get/5
     *
     * @param amount количество запрашиваемых вопросов (часть пути)
     * @return коллекция случайных уникальных вопросов
     * @throws com.example.exam.exception.InvalidAmountException если запрошено больше, чем есть
     */
    @GetMapping("/get/{amount}")
    public Collection<Question> getQuestions(@PathVariable int amount) {
        return examinerService.getQuestions(amount);
    }
}