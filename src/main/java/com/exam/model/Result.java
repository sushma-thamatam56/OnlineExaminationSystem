
package com.exam.model;

import java.sql.Timestamp;

public class Result {

    private int resultId;
    private int studentId;
    private int examId;
    private int totalQuestions;
    private int attempted;
    private int correctAnswers;
    private int score;
    private Timestamp submittedAt;

    // Default Constructor
    public Result() {

    }

    // Parameterized Constructor
    public Result(int resultId, int studentId, int examId,
                  int totalQuestions, int attempted,
                  int correctAnswers, int score,
                  Timestamp submittedAt) {

        this.resultId = resultId;
        this.studentId = studentId;
        this.examId = examId;
        this.totalQuestions = totalQuestions;
        this.attempted = attempted;
        this.correctAnswers = correctAnswers;
        this.score = score;
        this.submittedAt = submittedAt;
    }

    // Getters and Setters
    public int getResultId() {
        return resultId;
    }

    public void setResultId(int resultId) {
        this.resultId = resultId;
    }

    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public int getExamId() {
        return examId;
    }

    public void setExamId(int examId) {
        this.examId = examId;
    }

    public int getTotalQuestions() {
        return totalQuestions;
    }

    public void setTotalQuestions(int totalQuestions) {
        this.totalQuestions = totalQuestions;
    }

    public int getAttempted() {
        return attempted;
    }

    public void setAttempted(int attempted) {
        this.attempted = attempted;
    }

    public int getCorrectAnswers() {
        return correctAnswers;
    }

    public void setCorrectAnswers(int correctAnswers) {
        this.correctAnswers = correctAnswers;
    }

    public int getScore() {
        return score;
    }

    public void setScore(int score) {
        this.score = score;
    }

    public Timestamp getSubmittedAt() {
        return submittedAt;
    }

    public void setSubmittedAt(Timestamp submittedAt) {
        this.submittedAt = submittedAt;
    }
}
