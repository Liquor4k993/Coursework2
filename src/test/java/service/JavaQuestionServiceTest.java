package service;

import com.example.exam.model.Question;
import com.example.exam.repository.JavaQuestionRepository;
import com.example.exam.service.JavaQuestionService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * Тесты для JavaQuestionService
 * Используем Mockito для изоляции тестируемого сервиса от репозитория
 */
@ExtendWith(MockitoExtension.class)
@DisplayName("Тесты JavaQuestionService")
class JavaQuestionServiceTest {

    private JavaQuestionService javaQuestionService;

    @Mock
    private JavaQuestionRepository repository;

    private Question question1;
    private Question question2;
    private Question duplicateQuestion;

    @BeforeEach
    void setUp() {
        // Создаем экземпляр сервиса с моком репозитория
        javaQuestionService = new JavaQuestionService(repository);

        // Подготавливаем тестовые данные
        question1 = new Question("What is Java?", "A programming language");
        question2 = new Question("What is OOP?", "Object-Oriented Programming");
        duplicateQuestion = new Question("What is Java?", "A programming language");
    }

    @Test
    @DisplayName("Добавление вопроса через строки должно создавать и добавлять вопрос")
    void addQuestionWithStringsShouldAddQuestion() {
        // Подготавливаем поведение мока
        when(repository.add(any(Question.class))).thenReturn(question1);

        // Выполняем тестируемый метод
        Question result = javaQuestionService.add("What is Java?", "A programming language");

        // Проверяем результаты
        assertEquals(question1, result);
        verify(repository, times(1)).add(any(Question.class));
    }

    @Test
    @DisplayName("Добавление объекта вопроса должно передавать его в репозиторий")
    void addQuestionShouldAddQuestion() {
        when(repository.add(question1)).thenReturn(question1);

        Question result = javaQuestionService.add(question1);

        assertEquals(question1, result);
        verify(repository, times(1)).add(question1);
    }

    @Test
    @DisplayName("Добавление дубликата не должно увеличивать количество вопросов")
    void addDuplicateQuestionShouldNotIncreaseSize() {
        Set<Question> questionsWithOneElement = Set.of(question1);

        when(repository.add(question1)).thenReturn(question1);
        when(repository.add(duplicateQuestion)).thenReturn(duplicateQuestion);
        when(repository.getAll()).thenReturn(questionsWithOneElement);

        // Добавляем первый вопрос
        javaQuestionService.add(question1);
        // Добавляем дубликат
        javaQuestionService.add(duplicateQuestion);

        Set<Question> result = javaQuestionService.getAll();

        assertEquals(1, result.size());
        assertTrue(result.contains(question1));
    }

    @Test
    @DisplayName("Удаление вопроса должно возвращать удаленный вопрос")
    void removeQuestionShouldRemoveQuestion() {
        when(repository.remove(question1)).thenReturn(question1);

        Question result = javaQuestionService.remove(question1);

        assertEquals(question1, result);
        verify(repository, times(1)).remove(question1);
    }

    @Test
    @DisplayName("Удаление вопроса из пустой коллекции должно возвращать null")
    void removeQuestionFromEmptyCollectionShouldReturnNull() {
        when(repository.remove(any(Question.class))).thenReturn(null);

        Question result = javaQuestionService.remove(question1);

        assertNull(result);
    }

    @Test
    @DisplayName("Получение всех вопросов должно возвращать все вопросы из репозитория")
    void getAllQuestionsShouldReturnAllQuestions() {
        Set<Question> expectedQuestions = Set.of(question1, question2);
        when(repository.getAll()).thenReturn(expectedQuestions);

        Set<Question> result = javaQuestionService.getAll();

        assertEquals(expectedQuestions, result);
        assertEquals(2, result.size());
        assertTrue(result.contains(question1));
        assertTrue(result.contains(question2));
    }

    @Test
    @DisplayName("Получение случайного вопроса должно возвращать существующий вопрос")
    void getRandomQuestionShouldReturnRandomQuestion() {
        Set<Question> questions = Set.of(question1, question2);
        when(repository.getAll()).thenReturn(questions);

        Question result = javaQuestionService.getRandomQuestion();

        assertNotNull(result);
        assertTrue(questions.contains(result));
    }

    @Test
    @DisplayName("Получение случайного вопроса из пустой коллекции должно возвращать null")
    void getRandomQuestionFromEmptyCollectionShouldReturnNull() {
        when(repository.getAll()).thenReturn(Set.of());

        Question result = javaQuestionService.getRandomQuestion();

        assertNull(result);
    }
}