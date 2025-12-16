package ru.otus.hw.domain;

import java.util.ArrayList;
import java.util.List;

public class TestResult {
    private final Student student;
    private final List<Question> answeredQuestions;
    private int rightAnswersCount;

    public TestResult(Student student) {
        this.student = student;
        this.answeredQuestions = new ArrayList<>();
        this.rightAnswersCount = 0;
    }

    // Метод для добавления ответа
    public void applyAnswer(Question question, boolean isCorrect) {
        answeredQuestions.add(question);
        if (isCorrect) {
            rightAnswersCount++;
        }
    }

    // Геттеры
    public Student getStudent() {
        return student;
    }

    public List<Question> getAnsweredQuestions() {
        return answeredQuestions;
    }

    public int getRightAnswersCount() {
        return rightAnswersCount;
    }

    // Метод для получения общего количества вопросов
    public int getTotalQuestions() {
        return answeredQuestions.size();
    }
}
