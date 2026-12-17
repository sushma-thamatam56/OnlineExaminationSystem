
package com.exam.controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.exam.dao.QuestionDAO;
import com.exam.dao.ResultDAO;
import com.exam.dao.ExamDAO;
import com.exam.model.Exam;
import com.exam.model.Question;
import com.exam.model.Result;
import com.exam.model.Student;
import com.exam.service.ResultService;

@WebServlet("/results")
public class ResultServlet extends HttpServlet {

    private QuestionDAO questionDAO = new QuestionDAO();
    private ResultDAO resultDAO = new ResultDAO();
    private ExamDAO examDAO = new ExamDAO();
    private ResultService resultService = new ResultService();

    // Display student results
    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("student") == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        Student student = (Student) session.getAttribute("student");

        List<Result> results =
                resultService.getResultsByStudentId(student.getStudentId());

        request.setAttribute("results", results);

        request.getRequestDispatcher("result.jsp")
                .forward(request, response);
    }

    // Submit examination
    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("student") == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        Student student = (Student) session.getAttribute("student");

        try {
            int examId = Integer.parseInt(request.getParameter("examId"));

            // Check duplicate attempt
            if (resultDAO.hasStudentAttemptedExam(
                    student.getStudentId(), examId)) {

                response.sendRedirect("exams?error=Already attempted");
                return;
            }

            // Get exam details
            Exam exam = examDAO.getExamById(examId);

            if (exam == null) {
                response.sendRedirect("exams?error=Invalid exam");
                return;
            }

            // Verify server-side exam start time
            String timerKey = "examStart_"
                    + student.getStudentId() + "_" + examId;

            Object startTimeObject = session.getAttribute(timerKey);

            if (!(startTimeObject instanceof Long)) {
                response.sendRedirect("exams?error=Exam session expired");
                return;
            }

            long startTime = (Long) startTimeObject;

            long durationMillis = exam.getDuration() * 60L * 1000L;

            long deadline = startTime + durationMillis;

            long currentTime = System.currentTimeMillis();

            // Allow 5 seconds for network delay
            boolean timeExpired = currentTime > deadline + 5000L;

            // Get questions
            List<Question> questions =
                    questionDAO.getQuestionsByExamId(examId);

            if (questions == null || questions.isEmpty()) {
                response.sendRedirect("exams?error=No questions available");
                return;
            }

            int attempted = 0;
            int correctAnswers = 0;
            int totalQuestions = questions.size();

            // Calculate score only if submitted within the allowed time
            if (!timeExpired) {

                for (Question question : questions) {

                    String answer = request.getParameter(
                            "answer_" + question.getQuestionId());

                    if (answer != null && !answer.trim().isEmpty()) {

                        attempted++;

                        if (answer.equalsIgnoreCase(
                                question.getCorrectOption())) {
                            correctAnswers++;
                        }
                    }
                }
            }

            int score = (correctAnswers * 100) / totalQuestions;

            Result result = new Result();

            result.setStudentId(student.getStudentId());
            result.setExamId(examId);
            result.setTotalQuestions(totalQuestions);
            result.setAttempted(attempted);
            result.setCorrectAnswers(correctAnswers);
            result.setScore(score);

            boolean saved = resultService.saveResult(result);

            if (saved) {

                // Remove timer after successful submission
                session.removeAttribute(timerKey);

                if (timeExpired) {
                    response.sendRedirect(
                            "results?message=Time expired. Zero score recorded");
                } else {
                    response.sendRedirect("results");
                }

            } else {
                response.sendRedirect(
                        "exams?error=Submission failed or already attempted");
            }

        } catch (NumberFormatException e) {
            response.sendRedirect("exams?error=Invalid exam");
        }
    }
}
