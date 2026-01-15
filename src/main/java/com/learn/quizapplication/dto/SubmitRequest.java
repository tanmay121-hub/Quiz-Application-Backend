package com.learn.quizapplication.dto;

import java.util.Map;

public class SubmitRequest {
    private Map<Integer, String> answers; // mapping qId to selected options

    public Map<Integer, String> getAnswers() {
        return answers;
    }

    public void setAnswers(Map<Integer, String> answers) {
        this.answers = answers;
    }

}
