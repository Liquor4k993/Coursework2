package com.example.exam.service;

import com.example.exam.model.Question;
import com.example.exam.repository.JavaQuestionRepository;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import java.util.Random;
import java.util.Set;

/**
 * Сервис для работы с вопросами по Java
 * Реализует бизнес-логику для Java вопросов
 */
@Service  // Аннотация Spring для обозначения компонента сервиса
@Qualifier("javaQuestionService")  // Квалификатор для различения бинов
public class JavaQuestionService implements QuestionService {

    private final JavaQuestionRepository repository;  // Репозиторий для хранения
    private final Random random = new Random();  // Генератор случайных чисел

    /**
     * Конструктор с внедрением зависимости репозитория
     * @param repository репозиторий Java вопросов
     */
    public JavaQuestionService(JavaQuestionRepository repository) {
        this.repository = repository;
    }

    /**
     * Добавляет вопрос по тексту вопроса и ответа
     * Создает объект Question и передает в репозиторий
     */
    @Override
    public Question add(String question, String answer) {
        return add(new Question(question, answer));
    }

    /**
     * Добавляет готовый объект вопроса в репозиторий
     */
    @Override
    public Question add(Question question) {
        return repository.add(question);
    }

    /**
     * Удаляет вопрос из репозитория
     */
    @Override
    public Question remove(Question question) {
        return repository.remove(question);
    }

    /**
     * Возвращает все вопросы из репозитория
     */
    @Override
    public Set<Question> getAll() {
        return repository.getAll();
    }

    /**
     * Возвращает случайный вопрос
     * Алгоритм:
     * 1. Получаем все вопросы
     * 2. Если вопросов нет, возвращаем null
     * 3. Генерируем случайный индекс от 0 до размера коллекции
     * 4. Пропускаем нужное количество элементов и берем первый
     */
    @Override
    public Question getRandomQuestion() {
        Set<Question> questions = getAll();
        if (questions.isEmpty()) {
            return null;  // Нет вопросов для выбора
        }
        int randomIndex = random.nextInt(questions.size());
        return questions.stream()
                .skip(randomIndex)  // Пропускаем элементы до нужного индекса
                .findFirst()        // Берем первый элемент после пропуска
                .orElse(null);      // Если не нашли (не должно случиться)
    }
}