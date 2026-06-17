package com.example.quizapplication.service;

import com.example.quizapplication.model.Question;
import com.example.quizapplication.repository.QuizRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class QuizService {

    private final QuizRepository quizRepository;

    public QuizService(QuizRepository quizRepository) {
        this.quizRepository = quizRepository;
    }

    public List<Question> getAllQuestions() {
        return quizRepository.getAllQuestions();
    }
}