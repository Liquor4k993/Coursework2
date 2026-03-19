package com.example.exam.controller;

import com.example.exam.model.Question;
import com.example.exam.service.ExaminerService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.Collection;

/**
 * Формирует случайные наборы вопросов
 */
@RestController
@RequestMapping("/exam")
public class ExamController {

    private final ExaminerService examinerService;

    /**
     * Конструктор с внедрением сервиса экзаменатора
     */
    public ExamController(ExaminerService examinerService) {
        this.examinerService = examinerService;
    }

    /**
     * Получение случайных вопросов для экзамена
     * HTTP метод: GET
     */
    @GetMapping("/get/{amount}")
    public Collection<Question> getQuestions(@PathVariable int amount) {
        return examinerService.getQuestions(amount);
    }
}