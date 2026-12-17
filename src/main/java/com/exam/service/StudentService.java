
package com.exam.service;

import com.exam.dao.StudentDAO;
import com.exam.model.Student;

public class StudentService {

    private StudentDAO studentDAO = new StudentDAO();

    public boolean registerStudent(Student student) {

        if (student == null ||
            student.getName() == null ||
            student.getEmail() == null ||
            student.getPassword() == null) {
            return false;
        }

        if (student.getName().trim().isEmpty() ||
            student.getEmail().trim().isEmpty() ||
            student.getPassword().trim().isEmpty()) {
            return false;
        }

        return studentDAO.registerStudent(student);
    }

    public Student loginStudent(String email, String password) {

        if (email == null || password == null ||
            email.trim().isEmpty() || password.trim().isEmpty()) {
            return null;
        }

        return studentDAO.loginStudent(email, password);
    }
}
