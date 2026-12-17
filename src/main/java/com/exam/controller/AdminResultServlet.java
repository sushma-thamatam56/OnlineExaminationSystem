
package com.exam.controller;

import java.io.IOException;
import java.util.List;

import com.exam.model.Admin;
import com.exam.model.Result;
import com.exam.service.ResultService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/adminResults")
public class AdminResultServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private ResultService resultService = new ResultService();

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("admin") == null) {
            response.sendRedirect("admin-login.jsp");
            return;
        }

        List<Result> results = resultService.getAllResults();

        request.setAttribute("results", results);

        request.getRequestDispatcher("admin-results.jsp")
               .forward(request, response);
    }
}
