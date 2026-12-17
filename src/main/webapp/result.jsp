
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="java.util.List" %>
<%@ page import="com.exam.model.Result" %>
<%@ page import="com.exam.model.Student" %>

<%
    Student student = (Student) session.getAttribute("student");

    if (student == null) {
        response.sendRedirect("login.jsp");
        return;
    }

    List<Result> results =
        (List<Result>) request.getAttribute("results");
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>My Examination Results</title>

<link rel="stylesheet" href="css/style.css">

<style>
    .page-header {
        background: linear-gradient(135deg, #54243B, #75445C);
        padding: 30px;
        border-radius: 14px;
        color: white;
        margin-bottom: 25px;
    }

    .page-header h1 {
        color: white;
    }

    .result-card {
        background: white;
        padding: 25px;
        border-radius: 12px;
        margin-bottom: 20px;
        box-shadow: var(--shadow);
        border-left: 5px solid var(--champagne);
    }

    .score {
        font-size: 25px;
        font-weight: bold;
        color: var(--burgundy);
    }

    .empty-message {
        background: white;
        padding: 30px;
        border-radius: 12px;
        text-align: center;
    }
</style>

</head>

<body>

<nav class="navbar">

    <h2>Online Examination System</h2>

    <div>
        <a href="exams">Dashboard</a>
        <a href="logout">Logout</a>
    </div>

</nav>

<div class="container">

    <div class="page-header">

        <h1>My Examination Results</h1>

        <p>Track your examination performance.</p>

    </div>

    <%
        if (results == null || results.isEmpty()) {
    %>

        <div class="empty-message">
            <h3>No Results Yet</h3>
            <p>Complete an examination to see your results here.</p>
        </div>

    <%
        } else {
            for (Result result : results) {
    %>

        <div class="result-card">

            <h3>Examination Result #<%= result.getResultId() %></h3>

            <p>Exam ID: <%= result.getExamId() %></p>

            <p>Total Questions: <%= result.getTotalQuestions() %></p>

            <p>Attempted: <%= result.getAttempted() %></p>

            <p>Correct Answers: <%= result.getCorrectAnswers() %></p>

            <p class="score">
                Score: <%= result.getScore() %>%
            </p>

        </div>

    <%
            }
        }
    %>

</div>

<footer class="footer">
    Online Examination System | Student Portal
</footer>

</body>
</html>
