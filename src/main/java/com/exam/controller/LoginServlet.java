
package com.exam.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.exam.model.Student;
import com.exam.service.StudentService;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private StudentService studentService = new StudentService();

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String email = request.getParameter("email");
        String password = request.getParameter("password");

        Student student = studentService.loginStudent(email, password);

        if (student != null) {

            HttpSession session = request.getSession();
            session.setAttribute("student", student);

            response.sendRedirect("exams");

        } else {

            response.sendRedirect("login.jsp?error=Invalid email or password");
        }
    }
}
