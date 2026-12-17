
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Student Registration | Online Examination System</title>

<link rel="stylesheet" href="css/style.css">

</head>
<body>

<div class="form-container">

    <h2>Create Account</h2>

    <p style="text-align:center; color:#81747B; margin-bottom:25px;">
        Register to start your examinations.
    </p>

    <%
        String error = request.getParameter("error");

        if (error != null) {
    %>
        <div class="error-message">
            <%= error %>
        </div>
    <%
        }
    %>

    <form action="register" method="post">

        <div class="form-group">
            <label>Full Name</label>
            <input type="text" name="name"
                   placeholder="Enter your full name" required>
        </div>

        <div class="form-group">
            <label>Email Address</label>
            <input type="email" name="email"
                   placeholder="Enter your email" required>
        </div>

        <div class="form-group">
            <label>Password</label>
            <input type="password" name="password"
                   placeholder="Create a password" required>
        </div>

        <button type="submit" style="width:100%;">
            Register
        </button>

    </form>

    <p style="text-align:center; margin-top:20px;">
        Already have an account?
        <a href="login.jsp">Login here</a>
    </p>

</div>

</body>
</html>
