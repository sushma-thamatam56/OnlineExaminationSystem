
<%@ page import="java.util.List" %>
<%@ page import="com.exam.model.Exam" %>
<%@ page import="com.exam.model.Student" %>
<%@ page import="com.exam.dao.ResultDAO" %>

<%
    Student student = (Student) session.getAttribute("student");

    if (student == null) {
        response.sendRedirect("login.jsp");
        return;
    }

    List<Exam> exams = (List<Exam>) request.getAttribute("exams");

    ResultDAO resultDAO = new ResultDAO();
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Student Dashboard</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>

<nav class="navbar">
    <h2>Online Examination System</h2>
    <div>
        <a href="results">My Results</a>
        <a href="logout">Logout</a>
    </div>
</nav>

<div class="container">

    <h1>Welcome, <%= student.getName() %>!</h1>
    <p>Available Examinations</p>

    <div class="exam-container">

        <%
            if (exams != null && !exams.isEmpty()) {

                for (Exam exam : exams) {

                    if ("ACTIVE".equalsIgnoreCase(exam.getStatus())) {

                        boolean attempted = resultDAO.hasStudentAttemptedExam(
                                student.getStudentId(), exam.getExamId());
        %>

        <div class="exam-card">

            <h2><%= exam.getExamName() %></h2>

            <p><%= exam.getDescription() %></p>

            <p>
                <strong>Duration:</strong>
                <%= exam.getDuration() %> minutes
            </p>

            <p>
                <strong>Total Questions:</strong>
                <%= exam.getTotalQuestions() %>
            </p>

            <% if (attempted) { %>

                <button class="btn-secondary" disabled>
                    Already Attempted
                </button>

            <% } else { %>

                <form action="questions" method="get">
                    <input type="hidden" name="examId"
                           value="<%= exam.getExamId() %>">

                    <button type="submit" class="btn-primary">
                        Start Exam
                    </button>
                </form>

            <% } %>

        </div>

        <%
                    }
                }

            } else {
        %>

            <p>No examinations are currently available.</p>

        <%
            }
        %>

    </div>

</div>

<footer class="footer">
    <p>Online Examination System</p>
</footer>

</body>
</html>
