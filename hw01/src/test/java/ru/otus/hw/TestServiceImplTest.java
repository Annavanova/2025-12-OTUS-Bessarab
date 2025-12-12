package ru.otus.hw;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import ru.otus.hw.dao.QuestionDao;
import ru.otus.hw.domain.Answer;
import ru.otus.hw.domain.Question;
import ru.otus.hw.domain.Student;
import ru.otus.hw.domain.TestResult;
import ru.otus.hw.service.IOService;
import ru.otus.hw.service.TestService;
import ru.otus.hw.service.TestServiceImpl;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.Arrays;
import java.util.List;

@ExtendWith(MockitoExtension.class)
public class TestServiceImplTest {
    @Mock
    private QuestionDao questionDao;

    @Mock
    private IOService ioService;

    @InjectMocks
    private TestServiceImpl testService;

    @Test
    void shouldReturnCorrectNumberOfRightAnswers() {
        Student student = new Student("John", "Doe");
        List<Question> questions = createTestQuestions(3);

        when(questionDao.findAll()).thenReturn(questions);

        // Исправлено: используем eq() для конкретных значений
        when(ioService.readIntForRange(eq(1), eq(2), anyString()))
                .thenReturn(1)  // правильный ответ на первый вопрос
                .thenReturn(2)  // неправильный ответ на второй вопрос
                .thenReturn(1); // правильный ответ на третий вопрос

        // When
        TestResult result = testService.executeTestFor(student);

        // Then
        assertNotNull(result);
        assertEquals(2, result.getRightAnswersCount());
        assertEquals(3, result.getTotalQuestions());
    }

    @Test
    void shouldHandleEmptyQuestionList() {
        // Given
        Student student = new Student("Jane", "Smith");
        when(questionDao.findAll()).thenReturn(Arrays.asList());

        // When
        TestResult result = testService.executeTestFor(student);

        // Then
        assertNotNull(result);
        assertEquals(0, result.getRightAnswersCount());
        assertEquals(0, result.getTotalQuestions());
    }

    private List<Question> createTestQuestions(int count) {
        Question question = new Question("Test question?", Arrays.asList(
                new Answer("Correct answer", true),
                new Answer("Wrong answer", false)
        ));

        Question[] questions = new Question[count];
        Arrays.fill(questions, question);
        return Arrays.asList(questions);
    }
}
