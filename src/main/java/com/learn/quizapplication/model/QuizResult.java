package com.learn.quizapplication.model;

import java.sql.Timestamp;

public class QuizResult {
    private Integer id;
    private Integer score;
    private Integer total;
    private Timestamp createdAt;

    public QuizResult(Integer score, Integer total) {
        this.score = score;
        this.total = total;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }


    public Integer getScore() {
        return score;
    }

    public void setScore(Integer score) {
        this.score = score;
    }

    public Integer getTotal() {
        return total;
    }

    public void setTotal(Integer total) {
        this.total = total;
    }

    public Timestamp getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Timestamp createdAt) {
        this.createdAt = createdAt;
    }
}
