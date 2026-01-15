package com.learn.quizapplication.repository;

import com.learn.quizapplication.model.QuizQuestion;
import com.learn.quizapplication.model.QuizResult;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@Repository
public class QuizRepository {
    private final JdbcTemplate jdbcTemplate;

    public QuizRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private static final RowMapper<QuizQuestion> QUESTION_ROW_MAPPER = new RowMapper<>() {
        @Override
        public QuizQuestion mapRow(ResultSet rs, int rowNum) throws SQLException {
            return new QuizQuestion(
                    rs.getInt("id"),
                    rs.getString("question"),
                    rs.getString("option_a"),
                    rs.getString("option_b"),
                    rs.getString("option_c"),
                    rs.getString("option_d"),
                    rs.getString("correct_option")
            );
        }
    };

    // new question
    public int saveQuestion(QuizQuestion q) {
        String sql = "INSERT INTO quiz_question (question, option_a, option_b, option_c, option_d, correct_option) VALUES (?, ?, ?, ?, ?, ?)";
        return jdbcTemplate.update(sql,
                q.getQuestion(),
                q.getOptionA(),
                q.getOptionB(),
                q.getOptionC(),
                q.getOptionD(),
                q.getCorrectOption());
    }

    //  Find all questions
    public List<QuizQuestion> findAllQuestions() {
        String sql = "SELECT * FROM quiz_question";
        return jdbcTemplate.query(sql, QUESTION_ROW_MAPPER);
    }

    // Find correct option by ID
    public String findCorrectOptionById(int id) {
        try {
            String sql = "SELECT correct_option FROM quiz_question WHERE id = ?";
            return jdbcTemplate.queryForObject(sql, String.class, id);
        } catch (Exception e) {
            return null; // id not found
        }
    }

    // 4. Save Result
    public void saveResult(QuizResult result) {
        String sql = "INSERT INTO quiz_result (username, score, total) VALUES (?, ?, ?)";
        jdbcTemplate.update(sql, "Anonymous", result.getScore(), result.getTotal());
    }
}
