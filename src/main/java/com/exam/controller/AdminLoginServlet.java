
package com.exam.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.exam.dao.AdminDAO;
import com.exam.model.Admin;

@WebServlet("/adminLogin")
public class AdminLoginServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private AdminDAO adminDAO = new AdminDAO();

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String username = request.getParameter("username");
        String password = request.getParameter("password");

        Admin admin = adminDAO.loginAdmin(username, password);

        if (admin != null) {

            HttpSession oldSession = request.getSession(false);

            if (oldSession != null) {
                oldSession.invalidate();
            }

            HttpSession session = request.getSession(true);

            session.setAttribute("admin", admin);
            session.setMaxInactiveInterval(30 * 60);

            System.out.println("Admin login successful.");
            System.out.println("Admin session ID: " + session.getId());

            response.sendRedirect(
                request.getContextPath() + "/admin-dashboard.jsp"
            );

        } else {

            response.sendRedirect(
                request.getContextPath() +
                "/admin-login.jsp?error=Invalid username or password"
            );
        }
    }
}
