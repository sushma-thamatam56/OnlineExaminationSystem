
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="java.util.List" %>
<%@ page import="com.exam.model.Result" %>
<%@ page import="com.exam.model.Admin" %>

<%
    Admin admin = (Admin) session.getAttribute("admin");

    if (admin == null) {
        response.sendRedirect("admin-login.jsp");
        return;
    }

    List<Result> results =
        (List<Result>) request.getAttribute("results");
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Student Results | Admin Portal</title>

<link rel="stylesheet" href="css/style.css">

<style>
    .page-header {
        background: linear-gradient(135deg, #54243B, #75445C);
        color: white;
        padding: 30px;
        border-radius: 14px;
        margin-bottom: 25px;
    }

    .page-header h1 {
        color: white;
    }

    .results-card {
        background: white;
        padding: 25px;
        border-radius: 14px;
        box-shadow: var(--shadow);
        overflow-x: auto;
    }

    .score-badge {
        display: inline-block;
        background: #EAF5EE;
        color: #327A56;
        padding: 6px 12px;
        border-radius: 20px;
        font-weight: bold;
    }

    .empty-message {
        text-align: center;
        padding: 35px;
        color: var(--text-muted);
    }

    .back-link {
        display: inline-block;
        margin-top: 25px;
        font-weight: bold;
    }
</style>

</head>

<body>

<nav class="navbar">

    <h2>Online Examination System</h2>

    <div>
        <a href="admin-dashboard.jsp">Dashboard</a>
        <a href="admin-logout">Logout</a>
    </div>

</nav>

<div class="container">

    <div class="page-header">

        <h1>Student Examination Results</h1>

        <p>Monitor student performance and examination scores.</p>

    </div>

    <div class="results-card">

        <h2>All Results</h2>

        <%
            if (results == null || results.isEmpty()) {
        %>

            <div class="empty-message">
                <h3>No Results Available</h3>
                <p>Student results will appear here after examinations.</p>
            </div>

        <%
            } else {
        %>

            <table>

                <tr>
                    <th>Result ID</th>
                    <th>Student ID</th>
                    <th>Exam ID</th>
                    <th>Total Questions</th>
                    <th>Attempted</th>
                    <th>Correct Answers</th>
                    <th>Score</th>
                </tr>

                <%
                    for (Result result : results) {
                %>

                <tr>
                    <td><%= result.getResultId() %></td>
                    <td><%= result.getStudentId() %></td>
                    <td><%= result.getExamId() %></td>
                    <td><%= result.getTotalQuestions() %></td>
                    <td><%= result.getAttempted() %></td>
                    <td><%= result.getCorrectAnswers() %></td>

                    <td>
                        <span class="score-badge">
                            <%= result.getScore() %>%
                        </span>
                    </td>
                </tr>

                <%
                    }
                %>

            </table>

        <%
            }
        %>

    </div>

    <a href="admin-dashboard.jsp" class="back-link">
        ← Back to Admin Dashboard
    </a>

</div>

<footer class="footer">
    Online Examination System | Admin Portal
</footer>

</body>
</html>
