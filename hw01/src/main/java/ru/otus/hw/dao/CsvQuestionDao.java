package ru.otus.hw.dao;

import lombok.Value;
import org.springframework.core.io.ClassPathResource;
import ru.otus.hw.domain.Answer;
import ru.otus.hw.domain.Question;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

public class CsvQuestionDao implements QuestionDao{
    private final String csvFileName;

    public CsvQuestionDao(String csvFileName) {
        this.csvFileName = csvFileName;
    }

    @Override
    public List<Question> findAll() {
        List<Question> questions = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(new ClassPathResource(csvFileName).getInputStream()))) {

            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length >= 3) {
                    String questionText = parts[0];
                    List<Answer> answers = new ArrayList<>();

                    for (int i = 1; i < parts.length; i += 2) {
                        if (i + 1 < parts.length) {
                            String answerText = parts[i];
                            boolean isCorrect = Boolean.parseBoolean(parts[i + 1]);
                            answers.add(new Answer(answerText, isCorrect));
                        }
                    }

                    questions.add(new Question(questionText, answers));
                }
            }
        } catch (Exception e) {
            throw new RuntimeException("Error reading questions file", e);
        }

        return questions;
    }
}
