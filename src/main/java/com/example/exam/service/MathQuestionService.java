package com.example.exam.service;

import com.example.exam.model.Question;
import com.example.exam.repository.MathQuestionRepository;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import java.util.Random;
import java.util.Set;

/**
 * Сервис для работы с математическими вопросами
 * Полностью аналогичен JavaQuestionService, но для математики
 */
@Service
@Qualifier("mathQuestionService")
public class MathQuestionService implements QuestionService {

    private final MathQuestionRepository repository;
    private final Random random = new Random();

    public MathQuestionService(MathQuestionRepository repository) {
        this.repository = repository;
    }

    @Override
    public Question add(String question, String answer) {
        return add(new Question(question, answer));
    }

    @Override
    public Question add(Question question) {
        return repository.add(question);
    }

    @Override
    public Question remove(Question question) {
        return repository.remove(question);
    }

    @Override
    public Set<Question> getAll() {
        return repository.getAll();
    }

    @Override
    public Question getRandomQuestion() {
        Set<Question> questions = getAll();
        if (questions.isEmpty()) {
            return null;
        }
        int randomIndex = random.nextInt(questions.size());
        return questions.stream()
                .skip(randomIndex)
                .findFirst()
                .orElse(null);
    }
}