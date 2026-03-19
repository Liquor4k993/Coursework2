package service;

import com.example.exam.exception.InvalidAmountException;
import com.example.exam.model.Question;
import com.example.exam.service.ExaminerServiceImpl;
import com.example.exam.service.QuestionService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.annotation.Qualifier;

import java.util.Collection;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * Тесты для ExaminerServiceImpl
 */
@ExtendWith(MockitoExtension.class)
@DisplayName("Тесты ExaminerServiceImpl")
class ExaminerServiceImplTest {

    private ExaminerServiceImpl examinerService;

    @Mock
    @Qualifier("javaQuestionService")
    private QuestionService javaQuestionService;

    @Mock
    @Qualifier("mathQuestionService")
    private QuestionService mathQuestionService;

    private Question javaQuestion1;
    private Question javaQuestion2;
    private Question mathQuestion1;
    private Question mathQuestion2;

    @BeforeEach
    void setUp() {
        examinerService = new ExaminerServiceImpl(javaQuestionService, mathQuestionService);

        javaQuestion1 = new Question("Java Q1", "A1");
        javaQuestion2 = new Question("Java Q2", "A2");
        mathQuestion1 = new Question("Math Q1", "M1");
        mathQuestion2 = new Question("Math Q2", "M2");
    }

    @Test
    @DisplayName("Должен возвращать правильное количество вопросов")
    void getQuestionsShouldReturnCorrectAmount() {
        // Подготавливаем моки
        when(javaQuestionService.getAll()).thenReturn(Set.of(javaQuestion1, javaQuestion2));
        when(mathQuestionService.getAll()).thenReturn(Set.of(mathQuestion1, mathQuestion2));
        when(javaQuestionService.getRandomQuestion())
                .thenReturn(javaQuestion1, javaQuestion2);
        when(mathQuestionService.getRandomQuestion())
                .thenReturn(mathQuestion1, mathQuestion2);

        // Запрашиваем 3 вопроса
        Collection<Question> result = examinerService.getQuestions(3);

        // Проверяем
        assertEquals(3, result.size());
    }

    @Test
    @DisplayName("При запросе 0 вопросов должен возвращать пустую коллекцию")
    void getQuestionsWithAmountZeroShouldReturnEmptySet() {
        when(javaQuestionService.getAll()).thenReturn(Set.of(javaQuestion1));
        when(mathQuestionService.getAll()).thenReturn(Set.of());

        Collection<Question> result = examinerService.getQuestions(0);

        assertTrue(result.isEmpty());
    }

    @Test
    @DisplayName("При запросе больше вопросов, чем есть, должно выбрасываться исключение")
    void getQuestionsWithAmountGreaterThanAvailableShouldThrowException() {
        when(javaQuestionService.getAll()).thenReturn(Set.of(javaQuestion1));
        when(mathQuestionService.getAll()).thenReturn(Set.of());

        assertThrows(InvalidAmountException.class,
                () -> examinerService.getQuestions(2));
    }

    @Test
    @DisplayName("Должен гарантировать уникальность вопросов")
    void getQuestionsShouldNotContainDuplicates() {
        // Создаем дублирующиеся вопросы в разных сервисах
        Question duplicateJava = new Question("Same Q", "Same A");
        Question duplicateMath = new Question("Same Q", "Same A");

        when(javaQuestionService.getAll()).thenReturn(Set.of(duplicateJava));
        when(mathQuestionService.getAll()).thenReturn(Set.of(duplicateMath));
        when(javaQuestionService.getRandomQuestion()).thenReturn(duplicateJava);
        when(mathQuestionService.getRandomQuestion()).thenReturn(duplicateMath);

        Collection<Question> result = examinerService.getQuestions(1);

        assertEquals(1, result.size());
        assertTrue(result.contains(duplicateJava));
    }

    @Test
    @DisplayName("Должен комбинировать вопросы из разных предметов")
    void getQuestionsShouldCombineQuestionsFromDifferentSubjects() {
        when(javaQuestionService.getAll()).thenReturn(Set.of(javaQuestion1, javaQuestion2));
        when(mathQuestionService.getAll()).thenReturn(Set.of(mathQuestion1));
        when(javaQuestionService.getRandomQuestion())
                .thenReturn(javaQuestion1, javaQuestion2);
        when(mathQuestionService.getRandomQuestion())
                .thenReturn(mathQuestion1);

        Collection<Question> result = examinerService.getQuestions(2);

        assertEquals(2, result.size());
    }
}