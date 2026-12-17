
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="com.exam.model.Admin" %>
<%@ page import="com.exam.model.Exam" %>
<%@ page import="com.exam.dao.ExamDAO" %>
<%@ page import="java.util.List" %>

<%
    Admin admin = (Admin) session.getAttribute("admin");

    if (admin == null) {
        response.sendRedirect("admin-login.jsp");
        return;
    }

    String message = request.getParameter("message");
    String error = request.getParameter("error");

    ExamDAO examDAO = new ExamDAO();
    List<Exam> exams = examDAO.getAllExams();
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Admin Dashboard</title>

<link rel="stylesheet" href="css/style.css">

<style>
.admin-header {
    background: linear-gradient(135deg, #54243B, #75445C);
    color: white;
    padding: 35px;
    border-radius: 14px;
    margin-bottom: 30px;
}

.admin-header h1 {
    color: white;
}

.admin-grid {
    display: grid;
    grid-template-columns: repeat(auto-fit, minmax(300px, 1fr));
    gap: 25px;
}

.admin-card {
    background: white;
    padding: 25px;
    border-radius: 14px;
    box-shadow: var(--shadow);
    border-top: 4px solid var(--champagne);
}

.admin-card h2 {
    margin-bottom: 20px;
}

.admin-card button {
    width: 100%;
    margin-top: 10px;
}

.admin-card .form-group {
    margin-bottom: 15px;
}

.results-link {
    display: inline-block;
    background: var(--champagne);
    color: var(--burgundy);
    padding: 14px 22px;
    border-radius: 8px;
    font-weight: bold;
    margin-top: 25px;
}

.exam-list {
    margin-top: 30px;
}

.exam-item {
    background: white;
    padding: 18px;
    margin-bottom: 15px;
    border-radius: 10px;
    box-shadow: var(--shadow);
    display: flex;
    justify-content: space-between;
    align-items: center;
    gap: 15px;
    flex-wrap: wrap;
}

.delete-btn {
    background: #a83232;
    color: white;
    border: none;
    padding: 10px 18px;
    border-radius: 6px;
    cursor: pointer;
}

.archived-label {
    background: #eee8e8;
    color: #75445C;
    padding: 10px 18px;
    border-radius: 6px;
    font-weight: bold;
    display: inline-block;
}
</style>

</head>

<body>

<nav class="navbar">
    <h2>Online Examination System</h2>
    <a href="admin-logout">Logout</a>
</nav>

<div class="container">

    <div class="admin-header">
        <h1>Welcome, Admin!</h1>
        <p>Manage examinations, questions and student performance.</p>
    </div>

    <% if (message != null) { %>
        <div class="success-message"><%= message %></div>
    <% } %>

    <% if (error != null) { %>
        <div class="error-message"><%= error %></div>
    <% } %>

    <div class="admin-grid">

        <!-- ADD NEW EXAM -->

        <div class="admin-card">

            <h2>Add New Exam</h2>

            <form action="exams" method="post">

                <div class="form-group">
                    <label>Exam Name</label>
                    <input type="text" name="examName" required>
                </div>

                <div class="form-group">
                    <label>Description</label>
                    <textarea name="description" required></textarea>
                </div>

                <div class="form-group">
                    <label>Duration (Minutes)</label>
                    <input type="number" name="duration" min="1" required>
                </div>

                <div class="form-group">
                    <label>Total Questions</label>
                    <input type="number" name="totalQuestions" min="1" required>
                </div>

                <button type="submit">Add Exam</button>

            </form>

        </div>

        <!-- ADD NEW QUESTION -->

        <div class="admin-card">

            <h2>Add New Question</h2>

            <form action="questions" method="post">

                <div class="form-group">
                    <label>Exam ID</label>
                    <input type="number" name="examId" min="1" required>
                </div>

                <div class="form-group">
                    <label>Question</label>
                    <textarea name="questionText" required></textarea>
                </div>

                <div class="form-group">
                    <label>Option A</label>
                    <input type="text" name="optionA" required>
                </div>

                <div class="form-group">
                    <label>Option B</label>
                    <input type="text" name="optionB" required>
                </div>

                <div class="form-group">
                    <label>Option C</label>
                    <input type="text" name="optionC" required>
                </div>

                <div class="form-group">
                    <label>Option D</label>
                    <input type="text" name="optionD" required>
                </div>

                <div class="form-group">
                    <label>Correct Option</label>

                    <select name="correctOption" required>
                        <option value="">Select Answer</option>
                        <option value="A">Option A</option>
                        <option value="B">Option B</option>
                        <option value="C">Option C</option>
                        <option value="D">Option D</option>
                    </select>
                </div>

                <button type="submit">Add Question</button>

            </form>

        </div>

    </div>

    <!-- MANAGE EXAMS -->

    <div class="exam-list">

        <h2>Manage Exams</h2>

        <% if (exams != null && !exams.isEmpty()) {

            for (Exam exam : exams) {
        %>

        <div class="exam-item">

            <div>

                <h3><%= exam.getExamName() %></h3>

                <p>Exam ID: <%= exam.getExamId() %></p>

                <p>Duration: <%= exam.getDuration() %> minutes</p>

                <p>
                    Status:
                    <strong><%= exam.getStatus() %></strong>
                </p>

            </div>

            <% if ("ACTIVE".equalsIgnoreCase(exam.getStatus())) { %>

                <form action="exams" method="post"
                    onsubmit="return confirm('Are you sure you want to delete this exam?');">

                    <input type="hidden" name="action" value="delete">

                    <input type="hidden" name="examId"
                        value="<%= exam.getExamId() %>">

                    <button type="submit" class="delete-btn">
                        Delete Exam
                    </button>

                </form>

            <% } else { %>

                 <form action="exams" method="post"
        onsubmit="return confirm('Do you want to reactivate this exam?');">

        <input type="hidden" name="action" value="reactivate">

        <input type="hidden" name="examId"
            value="<%= exam.getExamId() %>">

        <button type="submit" class="btn-secondary">
            Reactivate Exam
        </button>

    </form>

            <% } %>

        </div>

        <%
            }

        } else {
        %>

            <p>No exams available.</p>

        <% } %>

    </div>

    <a href="adminResults" class="results-link">
        View All Student Results
    </a>

</div>

<footer class="footer">
    Online Examination System | Admin Portal
</footer>

</body>
</html>
