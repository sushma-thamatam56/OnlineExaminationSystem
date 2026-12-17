
package com.exam.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.exam.model.Result;
import com.exam.util.DBConnection;

public class ResultDAO {

    // Save exam result
    public boolean saveResult(Result result) {

        String sql = "INSERT INTO results "
                + "(student_id, exam_id, total_questions, attempted, "
                + "correct_answers, score) VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, result.getStudentId());
            ps.setInt(2, result.getExamId());
            ps.setInt(3, result.getTotalQuestions());
            ps.setInt(4, result.getAttempted());
            ps.setInt(5, result.getCorrectAnswers());
            ps.setInt(6, result.getScore());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    // Check whether student has already attempted an exam
    public boolean hasStudentAttemptedExam(int studentId, int examId) {

        String sql = "SELECT result_id FROM results "
                + "WHERE student_id = ? AND exam_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, studentId);
            ps.setInt(2, examId);

            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    // Get result by result ID
    public Result getResultById(int resultId) {

        String sql = "SELECT * FROM results WHERE result_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, resultId);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return extractResult(rs);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    // Get all results of a particular student
    public List<Result> getResultsByStudentId(int studentId) {

        List<Result> results = new ArrayList<>();

        String sql = "SELECT * FROM results WHERE student_id = ? "
                + "ORDER BY submitted_at DESC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, studentId);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    results.add(extractResult(rs));
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return results;
    }

    // Get all results of a particular exam
    public List<Result> getResultsByExamId(int examId) {

        List<Result> results = new ArrayList<>();

        String sql = "SELECT * FROM results WHERE exam_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, examId);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    results.add(extractResult(rs));
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return results;
    }

    // Get all examination results
    public List<Result> getAllResults() {

        List<Result> results = new ArrayList<>();

        String sql = "SELECT * FROM results ORDER BY submitted_at DESC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                results.add(extractResult(rs));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return results;
    }

    // Convert ResultSet data into Result object
    private Result extractResult(ResultSet rs) throws SQLException {

        Result result = new Result();

        result.setResultId(rs.getInt("result_id"));
        result.setStudentId(rs.getInt("student_id"));
        result.setExamId(rs.getInt("exam_id"));
        result.setTotalQuestions(rs.getInt("total_questions"));
        result.setAttempted(rs.getInt("attempted"));
        result.setCorrectAnswers(rs.getInt("correct_answers"));
        result.setScore(rs.getInt("score"));

        return result;
    }
}
