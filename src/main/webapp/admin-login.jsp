
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Admin Login | Online Examination System</title>

<link rel="stylesheet" href="css/style.css">

</head>
<body>

<div class="form-container">

    <h2>Admin Login</h2>

    <p style="text-align:center; color:#81747B; margin-bottom:25px;">
        Login to manage examinations and student results.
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

    <form action="adminLogin" method="post">

        <div class="form-group">
            <label>Username</label>
            <input type="text" name="username"
                   placeholder="Enter admin username" required>
        </div>

        <div class="form-group">
            <label>Password</label>
            <input type="password" name="password"
                   placeholder="Enter admin password" required>
        </div>

        <button type="submit" style="width:100%;">
            Login as Admin
        </button>

    </form>

    <p style="text-align:center; margin-top:20px;">
        <a href="login.jsp">Back to Student Login</a>
    </p>

</div>

</body>
</html>

