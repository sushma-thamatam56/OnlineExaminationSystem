
package com.exam.service;

import java.util.List;

import com.exam.dao.ExamDAO;
import com.exam.model.Exam;

public class ExamService {

    private ExamDAO examDAO = new ExamDAO();

    public boolean addExam(Exam exam) {

        if (exam == null ||
            exam.getExamName() == null ||
            exam.getExamName().trim().isEmpty()) {
            return false;
        }

        if (exam.getDuration() <= 0 ||
            exam.getTotalQuestions() <= 0) {
            return false;
        }

        return examDAO.addExam(exam);
    }

    public List<Exam> getAllExams() {
        return examDAO.getAllExams();
    }

    public Exam getExamById(int examId) {

        if (examId <= 0) {
            return null;
        }

        return examDAO.getExamById(examId);
    }

    public boolean updateExam(Exam exam) {

        if (exam == null || exam.getExamId() <= 0) {
            return false;
        }

        return examDAO.updateExam(exam);
    }

    public boolean deleteExam(int examId) {

        if (examId <= 0) {
            return false;
        }

        return examDAO.deleteExam(examId);
    }
}
