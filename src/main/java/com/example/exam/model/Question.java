package com.example.exam.model;

import java.util.Objects;

/**
 * Модель вопроса для экзамена
 */
public class Question {
    private final String question;  // Текст вопроса
    private final String answer;    // Правильный ответ

    /**
     * Конструктор для создания вопроса
     */
    public Question(String question, String answer) {
        this.question = question;
        this.answer = answer;
    }

    /**
     * Геттер для текста вопроса
     */
    public String getQuestion() {
        return question;
    }

    /**
     * Геттер для ответа
     */
    public String getAnswer() {
        return answer;
    }

    /**
     * Переопределение equals для сравнения объектов
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Question question1 = (Question) o;
        return Objects.equals(question, question1.question) &&
                Objects.equals(answer, question1.answer);
    }

    /**
     * Переопределение hashCode для корректной работы
     */
    @Override
    public int hashCode() {
        return Objects.hash(question, answer);
    }

    /**
     * Переопределение toString для удобного вывода
     */
    @Override
    public String toString() {
        return "Question{" +
                "question='" + question + '\'' +
                ", answer='" + answer + '\'' +
                '}';
    }
}