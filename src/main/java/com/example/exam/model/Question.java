package com.example.exam.model;

import java.util.Objects;

/**
 * Модель вопроса для экзамена
 * Содержит текст вопроса и правильный ответ
 */
public class Question {
    private final String question;  // Текст вопроса
    private final String answer;    // Правильный ответ

    /**
     * Конструктор для создания вопроса
     * @param question текст вопроса
     * @param answer ответ на вопрос
     */
    public Question(String question, String answer) {
        this.question = question;
        this.answer = answer;
    }

    /**
     * Геттер для текста вопроса
     * @return текст вопроса
     */
    public String getQuestion() {
        return question;
    }

    /**
     * Геттер для ответа
     * @return ответ на вопрос
     */
    public String getAnswer() {
        return answer;
    }

    /**
     * Переопределение equals для сравнения объектов
     * Два вопроса считаются равными, если у них совпадают question и answer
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
     * Переопределение hashCode для корректной работы в HashSet и HashMap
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