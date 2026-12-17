
package com.exam.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.exam.model.Exam;
import com.exam.util.DBConnection;

public class ExamDAO {

    // 1. Add Exam
    public boolean addExam(Exam exam) {

        String sql = "INSERT INTO exams (exam_name, description, duration, total_questions, status) VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, exam.getExamName());
            ps.setString(2, exam.getDescription());
            ps.setInt(3, exam.getDuration());
            ps.setInt(4, exam.getTotalQuestions());
            ps.setString(5, exam.getStatus());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    // 2. Get All Exams
    public List<Exam> getAllExams() {

        List<Exam> exams = new ArrayList<>();

        String sql = "SELECT * FROM exams";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Exam exam = new Exam();

                exam.setExamId(rs.getInt("exam_id"));
                exam.setExamName(rs.getString("exam_name"));
                exam.setDescription(rs.getString("description"));
                exam.setDuration(rs.getInt("duration"));
                exam.setTotalQuestions(rs.getInt("total_questions"));
                exam.setStatus(rs.getString("status"));

                exams.add(exam);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return exams;
    }

    // 3. Get Exam By ID
    public Exam getExamById(int examId) {

        String sql = "SELECT * FROM exams WHERE exam_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, examId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                Exam exam = new Exam();

                exam.setExamId(rs.getInt("exam_id"));
                exam.setExamName(rs.getString("exam_name"));
                exam.setDescription(rs.getString("description"));
                exam.setDuration(rs.getInt("duration"));
                exam.setTotalQuestions(rs.getInt("total_questions"));
                exam.setStatus(rs.getString("status"));

                return exam;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

    // 4. Update Exam
    public boolean updateExam(Exam exam) {

        String sql = "UPDATE exams SET exam_name = ?, description = ?, duration = ?, total_questions = ?, status = ? WHERE exam_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, exam.getExamName());
            ps.setString(2, exam.getDescription());
            ps.setInt(3, exam.getDuration());
            ps.setInt(4, exam.getTotalQuestions());
            ps.setString(5, exam.getStatus());
            ps.setInt(6, exam.getExamId());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    // 5. Delete Exam Safely
    public boolean deleteExam(int examId) {

        String checkSql = "SELECT COUNT(*) FROM results WHERE exam_id = ?";
        String deleteAnswersSql = "DELETE FROM exam_answers WHERE exam_id = ?";
        String deleteQuestionsSql = "DELETE FROM questions WHERE exam_id = ?";
        String deleteExamSql = "DELETE FROM exams WHERE exam_id = ?";
        String deactivateSql = "UPDATE exams SET status = 'INACTIVE' WHERE exam_id = ?";

        Connection con = null;

        try {
            con = DBConnection.getConnection();
            con.setAutoCommit(false);

            // Check whether students have results for this exam
            try (PreparedStatement checkPs = con.prepareStatement(checkSql)) {

                checkPs.setInt(1, examId);

                try (ResultSet rs = checkPs.executeQuery()) {

                    if (rs.next() && rs.getInt(1) > 0) {

                        // Preserve exam history
                        try (PreparedStatement deactivatePs =
                                 con.prepareStatement(deactivateSql)) {

                            deactivatePs.setInt(1, examId);

                            boolean updated = deactivatePs.executeUpdate() > 0;
                            con.commit();

                            return updated;
                        }
                    }
                }
            }

            // Delete dependent records first
            try (PreparedStatement answerPs =
                     con.prepareStatement(deleteAnswersSql);
                 PreparedStatement questionPs =
                     con.prepareStatement(deleteQuestionsSql);
                 PreparedStatement examPs =
                     con.prepareStatement(deleteExamSql)) {

                answerPs.setInt(1, examId);
                answerPs.executeUpdate();

                questionPs.setInt(1, examId);
                questionPs.executeUpdate();

                examPs.setInt(1, examId);
                int deleted = examPs.executeUpdate();

                con.commit();

                return deleted > 0;
            }

        } catch (Exception e) {

            e.printStackTrace();

            try {
                if (con != null) {
                    con.rollback();
                }
            } catch (Exception rollbackError) {
                rollbackError.printStackTrace();
            }

        } finally {

            try {
                if (con != null) {
                    con.setAutoCommit(true);
                    con.close();
                }
            } catch (Exception closeError) {
                closeError.printStackTrace();
            }
        }

        return false;
    }
}
