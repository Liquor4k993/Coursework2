package repository;

import com.example.exam.model.Question;
import com.example.exam.repository.JavaQuestionRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Тесты для JavaQuestionRepository
 */
@DisplayName("Тесты JavaQuestionRepository")
class JavaQuestionRepositoryTest {

    private JavaQuestionRepository repository;

    private Question question1;
    private Question question2;
    private Question duplicateQuestion;

    @BeforeEach
    void setUp() {
        repository = new JavaQuestionRepository();
        question1 = new Question("Test Q1", "A1");
        question2 = new Question("Test Q2", "A2");
        duplicateQuestion = new Question("Test Q1", "A1");
    }

    @Test
    @DisplayName("Добавление вопроса должно сохранять его")
    void addShouldAddQuestion() {
        repository.add(question1);

        Set<Question> questions = repository.getAll();

        assertEquals(1, questions.size());
        assertTrue(questions.contains(question1));
    }

    @Test
    @DisplayName("Добавление дубликата не должно увеличивать размер")
    void addDuplicateShouldNotIncreaseSize() {
        repository.add(question1);
        repository.add(duplicateQuestion);

        Set<Question> questions = repository.getAll();

        assertEquals(1, questions.size());
    }

    @Test
    @DisplayName("Удаление вопроса должно удалять его из хранилища")
    void removeShouldRemoveQuestion() {
        repository.add(question1);
        repository.add(question2);

        repository.remove(question1);

        Set<Question> questions = repository.getAll();
        assertEquals(1, questions.size());
        assertTrue(questions.contains(question2));
        assertFalse(questions.contains(question1));
    }

    @Test
    @DisplayName("Удаление несуществующего вопроса должно возвращать null")
    void removeNonExistentQuestionShouldReturnNull() {
        Question result = repository.remove(question1);

        assertNull(result);
        assertTrue(repository.getAll().isEmpty());
    }

    @Test
    @DisplayName("getAll должен возвращать неизменяемую коллекцию")
    void getAllShouldReturnUnmodifiableSet() {
        repository.add(question1);

        Set<Question> questions = repository.getAll();

        assertThrows(UnsupportedOperationException.class,
                () -> questions.add(question2));
    }
}