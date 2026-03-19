package com.example.exam.repository;

import com.example.exam.model.Question;
import org.springframework.stereotype.Repository;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/**
 * Репозиторий для хранения вопросов по Java
 * Использует HashSet для автоматического исключения дубликатов
 */
@Repository  // Аннотация Spring для обозначения компонента репозитория
public class JavaQuestionRepository implements QuestionRepository {

    // HashSet автоматически не допускает дубликатов благодаря equals() и hashCode()
    private final Set<Question> questions = new HashSet<>();

    /**
     * Добавляет вопрос в хранилище
     * HashSet.add() возвращает true, если элемент был добавлен (не было дубликата)
     */
    @Override
    public Question add(Question question) {
        questions.add(question);
        return question;
    }

    /**
     * Удаляет вопрос из хранилища
     * HashSet.remove() возвращает true, если элемент был удален
     */
    @Override
    public Question remove(Question question) {
        if (questions.remove(question)) {
            return question;
        }
        return null;  // Вопрос не найден
    }

    /**
     * Возвращает неизменяемую копию множества вопросов
     * Это защищает внутренние данные от изменений извне
     */
    @Override
    public Set<Question> getAll() {
        return Collections.unmodifiableSet(questions);
    }
}