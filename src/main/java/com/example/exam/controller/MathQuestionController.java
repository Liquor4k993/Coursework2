package com.example.exam.controller;

import com.example.exam.model.Question;
import com.example.exam.service.QuestionService;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.*;
import java.util.Set;

/**
 * REST контроллер для управления математическими вопросами
 */
@RestController
@RequestMapping("/exam/math")
public class MathQuestionController {

    private final QuestionService questionService;

    public MathQuestionController(@Qualifier("mathQuestionService") QuestionService questionService) {
        this.questionService = questionService;
    }

    /**
     * Добавление математического вопроса
     */
    @PostMapping("/add")
    public Question addQuestion(@RequestParam String question, @RequestParam String answer) {
        return questionService.add(question, answer);
    }

    /**
     * Удаление математического вопроса
     */
    @DeleteMapping("/remove")
    public Question removeQuestion(@RequestParam String question, @RequestParam String answer) {
        return questionService.remove(new Question(question, answer));
    }

    /**
     * Получение всех математических вопросов
     */
    @GetMapping
    public Set<Question> getAllQuestions() {
        return questionService.getAll();
    }
}