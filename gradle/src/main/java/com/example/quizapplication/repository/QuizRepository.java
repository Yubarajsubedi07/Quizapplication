package com.example.quizapplication.repository;

import com.example.quizapplication.model.Question;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class QuizRepository {

    public List<Question> getAllQuestions() {

        List<Question> questions = new ArrayList<>();

        questions.add(new Question(
                "What is the capital of Nepal?",
                "Kathmandu",
                "Pokhara",
                "Lalitpur",
                "Biratnagar",
                1
        ));

        questions.add(new Question(
                "What is the capital of Japan?",
                "Tokyo",
                "Osaka",
                "Kyoto",
                "Nagoya",
                1
        ));

        questions.add(new Question(
                "Which is the largest ocean?",
                "Atlantic",
                "Indian",
                "Pacific",
                "Arctic",
                3
        ));

        questions.add(new Question(
                "Which country has the Eiffel Tower?",
                "Germany",
                "Italy",
                "France",
                "Spain",
                3
        ));

        questions.add(new Question(
                "Which planet is known as the Red Planet?",
                "Earth",
                "Mars",
                "Venus",
                "Jupiter",
                2
        ));

        questions.add(new Question(
                "What is the capital of South Korea?",
                "Busan",
                "Daegu",
                "Seoul",
                "Incheon",
                3
        ));

        questions.add(new Question(
                "Which continent is Egypt in?",
                "Asia",
                "Europe",
                "Africa",
                "Australia",
                3
        ));

        questions.add(new Question(
                "Which country is famous for the Great Wall?",
                "India",
                "China",
                "Japan",
                "Thailand",
                2
        ));

        return questions;
    }
}