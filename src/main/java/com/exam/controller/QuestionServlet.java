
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
import com.exam.model.Admin;
import com.exam.model.Exam;
import com.exam.model.Question;
import com.exam.model.Student;

@WebServlet("/questions")
public class QuestionServlet extends HttpServlet {

    private QuestionDAO questionDAO = new QuestionDAO();
    private ResultDAO resultDAO = new ResultDAO();
    private ExamDAO examDAO = new ExamDAO();

    // Display exam questions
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

        try {
            int examId = Integer.parseInt(request.getParameter("examId"));

            // Check whether student already attempted
            if (resultDAO.hasStudentAttemptedExam(
                    student.getStudentId(), examId)) {

                response.sendRedirect("exams?error=Already attempted");
                return;
            }

            // Get exam details
            Exam exam = examDAO.getExamById(examId);

            if (exam == null || !"ACTIVE".equalsIgnoreCase(exam.getStatus())) {
                response.sendRedirect("exams?error=Exam unavailable");
                return;
            }

            // Create a unique timer key for this student and exam
            String timerKey = "examStart_"
                    + student.getStudentId() + "_" + examId;

            // Start timer only once
            if (session.getAttribute(timerKey) == null) {
                session.setAttribute(timerKey, System.currentTimeMillis());
            }

            // Get questions
            List<Question> questions =
                    questionDAO.getQuestionsByExamId(examId);

            for (Question question : questions) {
                question.setCorrectOption(null);
            }

            request.setAttribute("questions", questions);
            request.setAttribute("examId", examId);
            request.setAttribute("exam", exam);

            request.getRequestDispatcher("exam.jsp")
                    .forward(request, response);

        } catch (NumberFormatException e) {
            response.sendRedirect("exams?error=Invalid exam");
        }
    }

    // Admin: Add exam questions
    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("admin") == null) {
            response.sendRedirect("admin-login.jsp");
            return;
        }

        try {
            int examId = Integer.parseInt(request.getParameter("examId"));

            String questionText = request.getParameter("questionText");
            String optionA = request.getParameter("optionA");
            String optionB = request.getParameter("optionB");
            String optionC = request.getParameter("optionC");
            String optionD = request.getParameter("optionD");
            String correctOption = request.getParameter("correctOption");

            Question question = new Question();

            question.setExamId(examId);
            question.setQuestionText(questionText);
            question.setOptionA(optionA);
            question.setOptionB(optionB);
            question.setOptionC(optionC);
            question.setOptionD(optionD);
            question.setCorrectOption(correctOption);

            boolean added = questionDAO.addQuestion(question);

            if (added) {
                response.sendRedirect(
                        "admin-dashboard.jsp?message=Question added successfully");
            } else {
                response.sendRedirect(
                        "admin-dashboard.jsp?error=Question addition failed");
            }

        } catch (NumberFormatException e) {
            response.sendRedirect(
                    "admin-dashboard.jsp?error=Invalid exam ID");
        }
    }
}
