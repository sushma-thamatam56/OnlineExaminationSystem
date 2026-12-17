
package com.exam.controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.exam.model.Exam;
import com.exam.service.ExamService;
import com.exam.dao.ExamDAO;

@WebServlet("/exams")
public class ExamServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private ExamService examService = new ExamService();

    // DISPLAY STUDENT EXAMS
    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("student") == null) {

            response.sendRedirect(
                request.getContextPath() + "/login.jsp"
            );
            return;
        }

        List<Exam> exams = examService.getAllExams();

        request.setAttribute("exams", exams);

        request.getRequestDispatcher("/student-dashboard.jsp")
               .forward(request, response);
    }

    // ADMIN OPERATIONS
    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        System.out.println("ExamServlet POST called");

        if (session == null || session.getAttribute("admin") == null) {

            response.sendRedirect(
                request.getContextPath() +
                "/admin-login.jsp?error=Please login again"
            );
            return;
        }

        String action = request.getParameter("action");

        ExamDAO examDAO = new ExamDAO();

        // 1. DELETE / ARCHIVE EXAM
        if ("delete".equals(action)) {

            try {

                int examId = Integer.parseInt(
                    request.getParameter("examId")
                );

                boolean deleted = examDAO.deleteExam(examId);

                if (deleted) {

                    response.sendRedirect(
                        request.getContextPath() +
                        "/admin-dashboard.jsp?message=Exam deleted or archived successfully"
                    );

                } else {

                    response.sendRedirect(
                        request.getContextPath() +
                        "/admin-dashboard.jsp?error=Exam not deleted"
                    );
                }

            } catch (Exception e) {

                e.printStackTrace();

                response.sendRedirect(
                    request.getContextPath() +
                    "/admin-dashboard.jsp?error=Deletion failed"
                );
            }

            return;
        }

        // 2. REACTIVATE EXAM
        if ("reactivate".equals(action)) {

            try {

                int examId = Integer.parseInt(
                    request.getParameter("examId")
                );

                Exam exam = examDAO.getExamById(examId);

                if (exam != null) {

                    exam.setStatus("ACTIVE");

                    boolean updated = examDAO.updateExam(exam);

                    if (updated) {

                        response.sendRedirect(
                            request.getContextPath() +
                            "/admin-dashboard.jsp?message=Exam reactivated successfully"
                        );

                    } else {

                        response.sendRedirect(
                            request.getContextPath() +
                            "/admin-dashboard.jsp?error=Unable to reactivate exam"
                        );
                    }

                } else {

                    response.sendRedirect(
                        request.getContextPath() +
                        "/admin-dashboard.jsp?error=Exam not found"
                    );
                }

            } catch (Exception e) {

                e.printStackTrace();

                response.sendRedirect(
                    request.getContextPath() +
                    "/admin-dashboard.jsp?error=Reactivation failed"
                );
            }

            return;
        }

        // 3. ADD EXAM
        try {

            String examName = request.getParameter("examName");
            String description = request.getParameter("description");

            int duration = Integer.parseInt(
                request.getParameter("duration")
            );

            int totalQuestions = Integer.parseInt(
                request.getParameter("totalQuestions")
            );

            Exam exam = new Exam();

            exam.setExamName(examName);
            exam.setDescription(description);
            exam.setDuration(duration);
            exam.setTotalQuestions(totalQuestions);
            exam.setStatus("ACTIVE");

            boolean added = examService.addExam(exam);

            if (added) {

                response.sendRedirect(
                    request.getContextPath() +
                    "/admin-dashboard.jsp?message=Exam added successfully"
                );

            } else {

                response.sendRedirect(
                    request.getContextPath() +
                    "/admin-dashboard.jsp?error=Failed to add exam"
                );
            }

        } catch (Exception e) {

            e.printStackTrace();

            response.sendRedirect(
                request.getContextPath() +
                "/admin-dashboard.jsp?error=Invalid exam details"
            );
        }
    }
}
