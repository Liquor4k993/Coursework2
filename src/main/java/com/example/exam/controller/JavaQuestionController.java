package com.example.exam.controller;

import com.example.exam.model.Question;
import com.example.exam.service.QuestionService;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.*;
import java.util.Set;

/**
 * REST контроллер для управления вопросами по Java
 * Предоставляет API для добавления, удаления и просмотра Java вопросов
 */
@RestController  // Аннотация для создания REST API
@RequestMapping("/exam/java")  // Базовый путь для всех методов контроллера
public class JavaQuestionController {

    private final QuestionService questionService;

    /**
     * Конструктор с внедрением Java сервиса вопросов
     * @param questionService сервис Java вопросов
     */
    public JavaQuestionController(@Qualifier("javaQuestionService") QuestionService questionService) {
        this.questionService = questionService;
    }

    /**
     * Добавление нового вопроса
     * HTTP метод: POST
     * Пример: /exam/java/add?question=Что такое Java?&answer=Язык программирования
     *
     * @param question текст вопроса
     * @param answer ответ на вопрос
     * @return созданный объект вопроса
     */
    @PostMapping("/add")
    public Question addQuestion(@RequestParam String question, @RequestParam String answer) {
        return questionService.add(question, answer);
    }

    /**
     * Удаление существующего вопроса
     * HTTP метод: DELETE
     * Пример: /exam/java/remove?question=Что такое Java?&answer=Язык программирования
     *
     * @param question текст вопроса для удаления
     * @param answer ответ вопроса для удаления
     * @return удаленный объект вопроса
     */
    @DeleteMapping("/remove")
    public Question removeQuestion(@RequestParam String question, @RequestParam String answer) {
        return questionService.remove(new Question(question, answer));
    }

    /**
     * Получение всех вопросов
     * HTTP метод: GET
     * Пример: /exam/java
     *
     * @return множество всех Java вопросов
     */
    @GetMapping
    public Set<Question> getAllQuestions() {
        return questionService.getAll();
    }
}