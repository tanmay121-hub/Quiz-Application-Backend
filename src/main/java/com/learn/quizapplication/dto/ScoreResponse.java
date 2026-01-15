package com.learn.quizapplication.dto;

public class ScoreResponse {
    private int score;
    private int total;

    public ScoreResponse(int score, int total) {
        this.score = score;
        this.total = total;
    }

    public int getScore() {
        return score;
    }

    public int getTotal() {
        return total;
    }
}
