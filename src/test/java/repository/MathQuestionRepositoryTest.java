package repository;

import com.example.exam.model.Question;
import com.example.exam.repository.MathQuestionRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Тесты для MathQuestionRepository
 */
@DisplayName("Тесты MathQuestionRepository")
class MathQuestionRepositoryTest {

    private MathQuestionRepository repository;

    private Question question1;
    private Question question2;

    @BeforeEach
    void setUp() {
        repository = new MathQuestionRepository();
        question1 = new Question("2+2?", "4");
        question2 = new Question("5*5?", "25");
    }

    @Test
    @DisplayName("Добавление математического вопроса")
    void addShouldAddQuestion() {
        repository.add(question1);

        Set<Question> questions = repository.getAll();

        assertEquals(1, questions.size());
        assertTrue(questions.contains(question1));
    }

    @Test
    @DisplayName("Удаление математического вопроса")
    void removeShouldRemoveQuestion() {
        repository.add(question1);
        repository.add(question2);

        repository.remove(question1);

        Set<Question> questions = repository.getAll();
        assertEquals(1, questions.size());
        assertTrue(questions.contains(question2));
    }
}