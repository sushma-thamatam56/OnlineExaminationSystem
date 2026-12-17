
package com.exam.service;

import java.util.List;

import com.exam.dao.ResultDAO;
import com.exam.model.Result;

public class ResultService {

    private ResultDAO resultDAO = new ResultDAO();

    public boolean saveResult(Result result) {

        if (result == null ||
            result.getStudentId() <= 0 ||
            result.getExamId() <= 0 ||
            result.getTotalQuestions() <= 0 ||
            result.getAttempted() < 0 ||
            result.getCorrectAnswers() < 0 ||
            result.getScore() < 0) {
            return false;
        }

        return resultDAO.saveResult(result);
    }

    public Result getResultById(int resultId) {

        if (resultId <= 0) {
            return null;
        }

        return resultDAO.getResultById(resultId);
    }

    public List<Result> getResultsByStudentId(int studentId) {

        if (studentId <= 0) {
            return null;
        }

        return resultDAO.getResultsByStudentId(studentId);
    }

    public List<Result> getResultsByExamId(int examId) {

        if (examId <= 0) {
            return null;
        }

        return resultDAO.getResultsByExamId(examId);
    }

    public List<Result> getAllResults() {
        return resultDAO.getAllResults();
    }
}
