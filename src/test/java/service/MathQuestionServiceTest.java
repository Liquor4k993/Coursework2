package service;

import com.example.exam.model.Question;
import com.example.exam.repository.MathQuestionRepository;
import com.example.exam.service.MathQuestionService;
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
 * Тесты для MathQuestionService
 */
@ExtendWith(MockitoExtension.class)
@DisplayName("Тесты MathQuestionService")
class MathQuestionServiceTest {

    private MathQuestionService mathQuestionService;

    @Mock
    private MathQuestionRepository repository;

    private Question question1;
    private Question question2;

    @BeforeEach
    void setUp() {
        mathQuestionService = new MathQuestionService(repository);
        question1 = new Question("2+2?", "4");
        question2 = new Question("5*5?", "25");
    }

    @Test
    @DisplayName("Добавление математического вопроса через строки")
    void addQuestionWithStringsShouldAddQuestion() {
        when(repository.add(any(Question.class))).thenReturn(question1);

        Question result = mathQuestionService.add("2+2?", "4");

        assertEquals(question1, result);
    }

    @Test
    @DisplayName("Добавление объекта математического вопроса")
    void addQuestionShouldAddQuestion() {
        when(repository.add(question1)).thenReturn(question1);

        Question result = mathQuestionService.add(question1);

        assertEquals(question1, result);
    }

    @Test
    @DisplayName("Удаление математического вопроса")
    void removeQuestionShouldRemoveQuestion() {
        when(repository.remove(question1)).thenReturn(question1);

        Question result = mathQuestionService.remove(question1);

        assertEquals(question1, result);
    }

    @Test
    @DisplayName("Получение всех математических вопросов")
    void getAllQuestionsShouldReturnAllQuestions() {
        Set<Question> expectedQuestions = Set.of(question1, question2);
        when(repository.getAll()).thenReturn(expectedQuestions);

        Set<Question> result = mathQuestionService.getAll();

        assertEquals(expectedQuestions, result);
        assertEquals(2, result.size());
    }

    @Test
    @DisplayName("Получение случайного математического вопроса")
    void getRandomQuestionShouldReturnRandomQuestion() {
        Set<Question> questions = Set.of(question1, question2);
        when(repository.getAll()).thenReturn(questions);

        Question result = mathQuestionService.getRandomQuestion();

        assertNotNull(result);
        assertTrue(questions.contains(result));
    }
}