package com.example.exam.repository;

import com.example.exam.model.Question;
import org.springframework.stereotype.Repository;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/**
 * Репозиторий для хранения математических вопросов
 * Аналогичен JavaQuestionRepository, но для математики
 */
@Repository
public class MathQuestionRepository implements QuestionRepository {

    private final Set<Question> questions = new HashSet<>();

    @Override
    public Question add(Question question) {
        questions.add(question);
        return question;
    }

    @Override
    public Question remove(Question question) {
        if (questions.remove(question)) {
            return question;
        }
        return null;
    }

    @Override
    public Set<Question> getAll() {
        return Collections.unmodifiableSet(questions);
    }
}