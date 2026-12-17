
package com.exam.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.exam.model.Student;
import com.exam.service.StudentService;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private StudentService studentService = new StudentService();

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String password = request.getParameter("password");

        Student student = new Student();
        student.setName(name);
        student.setEmail(email);
        student.setPassword(password);

        boolean registered = studentService.registerStudent(student);

        if (registered) {
            response.sendRedirect("login.jsp?message=Registration successful");
        } else {
            response.sendRedirect("register.jsp?error=Registration failed");
        }
    }
}
