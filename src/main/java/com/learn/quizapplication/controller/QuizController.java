package com.learn.quizapplication.controller;

import com.learn.quizapplication.dto.QuestionDTO;
import com.learn.quizapplication.dto.ScoreResponse;
import com.learn.quizapplication.dto.SubmitRequest;
import com.learn.quizapplication.model.QuizQuestion;
import com.learn.quizapplication.service.QuizService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/api/quiz")
public class QuizController {
    private final QuizService quizService;

    public QuizController(QuizService quizService) {
        this.quizService = quizService;
    }

    // Get Quiz Questions
    @GetMapping("/questions")
    public ResponseEntity<List<QuestionDTO>> getQuestions() {
        List<QuestionDTO> questions = quizService.getQuestionsForFrontend();
        if (questions.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(questions, HttpStatus.OK);
    }

    // Submit Quiz Answers
    @PostMapping("/submit")
    public ResponseEntity<ScoreResponse> submitQuiz(@RequestBody SubmitRequest submitRequest) {
        ScoreResponse result = quizService.calculateScore(submitRequest);
        return new ResponseEntity<>(result, HttpStatus.OK);
    }

    // Add Quiz Question (Admin API)
    @PostMapping("/question")
    public ResponseEntity<String> addQuestion(@RequestBody QuizQuestion question) {
        try {
            quizService.addQuestion(question);
            return new ResponseEntity<>("Question added successfully", HttpStatus.CREATED);
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
        } catch (Exception e) {
            return new ResponseEntity<>("Internal Server Error", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
