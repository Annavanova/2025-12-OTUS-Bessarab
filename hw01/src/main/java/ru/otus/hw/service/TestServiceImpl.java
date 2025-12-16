package ru.otus.hw.service;

import ru.otus.hw.dao.QuestionDao;
import ru.otus.hw.domain.Answer;
import ru.otus.hw.domain.Question;
import ru.otus.hw.domain.Student;
import ru.otus.hw.domain.TestResult;

import java.util.List;

public class TestServiceImpl implements TestService{
    private final QuestionDao questionDao;
    private final IOService ioService;
    private int passingScore = 3;


    public TestServiceImpl(QuestionDao questionDao, IOService ioService) {
        this.questionDao = questionDao;
        this.ioService = ioService;
    }
    public void setPassingScore(int passingScore) {
        this.passingScore = passingScore;
    }

    @Override
    public TestResult executeTestFor(Student student) {
        ioService.printLine("");
        ioService.printFormattedLine("Please answer the questions below%n");

        List<Question> questions = questionDao.findAll();
        TestResult testResult = new TestResult(student);

        for (int qIndex = 0; qIndex < questions.size(); qIndex++) {
            Question question = questions.get(qIndex);
            ioService.printFormattedLine("Question %d: %s", qIndex + 1, question.getText());
            List<Answer> answers = question.getAnswers();

            // Выводим варианты ответов
            for (int i = 0; i < answers.size(); i++) {
                ioService.printFormattedLine("  %d) %s", i + 1, answers.get(i).getText());
            }

            // Получаем ответ пользователя
            int userAnswer = ioService.readIntForRange(
                    1,
                    answers.size(),
                    "Invalid input. Please enter a number between 1 and " + answers.size() + ": "
            );

            // Проверяем ответ
            boolean isCorrect = answers.get(userAnswer - 1).isCorrect();
            testResult.applyAnswer(question, isCorrect);

            // Даем обратную связь
            if (isCorrect) {
                ioService.printLine("✓ Correct!");
            } else {
                ioService.printLine("✗ Incorrect!");
            }
            ioService.printLine("");
        }

        // Выводим итоговые результаты
        displayResults(testResult, questions.size());

        return testResult;
    }

    private void displayResults(TestResult testResult, int totalQuestions) {
        ioService.printLine("=====================================");
        ioService.printFormattedLine("Test results for %s:",
                testResult.getStudent().getFullName());
        ioService.printFormattedLine("Correct answers: %d/%d",
                testResult.getRightAnswersCount(),
                totalQuestions);
        ioService.printFormattedLine("Score: %.1f%%",
                (testResult.getRightAnswersCount() * 100.0) / totalQuestions);

        if (testResult.getRightAnswersCount() >= passingScore) {
            ioService.printLine("✅ Congratulations! You passed the test!");
        } else {
            ioService.printFormattedLine("❌ Sorry, you need at least %d correct answers to pass.",
                    passingScore);
        }
        ioService.printLine("=====================================");
    }
}
