
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Student Login | Online Examination System</title>

<link rel="stylesheet" href="css/style.css">

</head>
<body>

<div class="form-container">

    <h2>Student Login</h2>

    <p style="text-align:center; color:#81747B; margin-bottom:25px;">
        Welcome back! Login to continue your examination.
    </p>

    <%
        String error = request.getParameter("error");
        String message = request.getParameter("message");

        if (error != null) {
    %>
        <div class="error-message">
            <%= error %>
        </div>
    <%
        }

        if (message != null) {
    %>
        <div class="success-message">
            <%= message %>
        </div>
    <%
        }
    %>

    <form action="login" method="post">

        <div class="form-group">
            <label>Email Address</label>
            <input type="email" name="email"
                   placeholder="Enter your email" required>
        </div>

        <div class="form-group">
            <label>Password</label>
            <input type="password" name="password"
                   placeholder="Enter your password" required>
        </div>

        <button type="submit" style="width:100%;">
            Login
        </button>

    </form>

    <p style="text-align:center; margin-top:20px;">
        Don't have an account?
        <a href="register.jsp">Register here</a>
    </p>

    <p style="text-align:center; margin-top:12px;">
        <a href="admin-login.jsp">Admin Login</a>
    </p>

</div>

</body>
</html>
