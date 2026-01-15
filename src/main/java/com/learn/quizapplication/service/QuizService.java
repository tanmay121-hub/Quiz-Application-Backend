package com.learn.quizapplication.service;

import com.learn.quizapplication.dto.QuestionDTO;
import com.learn.quizapplication.dto.ScoreResponse;
import com.learn.quizapplication.dto.SubmitRequest;
import com.learn.quizapplication.model.QuizQuestion;
import com.learn.quizapplication.repository.QuizRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
@Service
public class QuizService {
    private final QuizRepository quizRepository;

    public QuizService(QuizRepository quizRepository) {
        this.quizRepository = quizRepository;
    }

    // Add Question
    public void addQuestion(QuizQuestion question) {
        // Basic Validation
        if(question.getCorrectOption() == null || !question.getCorrectOption().matches("[A-D]")) {
            throw new IllegalArgumentException("Correct option must be A, B, C, or D");
        }
        quizRepository.saveQuestion(question);
    }

    public List<QuestionDTO> getQuestionsForFrontend() {
        List<QuizQuestion> allQuestions = quizRepository.findAllQuestions();

        return allQuestions.stream().map(q -> new QuestionDTO(
                q.getId(),
                q.getQuestion(),
                q.getOptionA(),
                q.getOptionB(),
                q.getOptionC(),
                q.getOptionD()
        )).collect(Collectors.toList());
    }

    public ScoreResponse calculateScore(SubmitRequest request) {
        int score = 0;
        int total = 0;
        Map<Integer, String> userAnswers = request.getAnswers();

        if (userAnswers == null || userAnswers.isEmpty()) {
            return new ScoreResponse(0, 0);
        }

        List<QuizQuestion> dbQuestions = quizRepository.findAllQuestions();
        total = dbQuestions.size();

        for (QuizQuestion q : dbQuestions) {
            if (userAnswers.containsKey(q.getId())) {
                String selectedOption = userAnswers.get(q.getId());
                if (selectedOption != null && selectedOption.equalsIgnoreCase(q.getCorrectOption())) {
                    score++;
                }
            }
        }

        return new ScoreResponse(score, total);
    }
}
