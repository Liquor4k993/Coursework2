package com.example.exam.controller;

import com.example.exam.model.Question;
import com.example.exam.service.QuestionService;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.*;
import java.util.Set;

/**
 * Предоставляет API для добавления, удаления и просмотра Java вопросов
 */
@RestController  // Аннотация для создания REST API
@RequestMapping("/exam/java")  // Базовый путь для всех методов контроллера
public class JavaQuestionController {

    private final QuestionService questionService;

    /**
     * Конструктор с внедрением Java сервиса вопросов
     */
    public JavaQuestionController(@Qualifier("javaQuestionService") QuestionService questionService) {
        this.questionService = questionService;
    }

    /**
     * Добавление нового вопроса
     * HTTP метод: POST
     */
    @PostMapping("/add")
    public Question addQuestion(@RequestParam String question, @RequestParam String answer) {
        return questionService.add(question, answer);
    }

    /**
     * Удаление существующего вопроса
     * HTTP метод: DELETE
     */
    @DeleteMapping("/remove")
    public Question removeQuestion(@RequestParam String question, @RequestParam String answer) {
        return questionService.remove(new Question(question, answer));
    }

    /**
     * Получение всех вопросов
     * HTTP метод: GET
     */
    @GetMapping
    public Set<Question> getAllQuestions() {
        return questionService.getAll();
    }
}