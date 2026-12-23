
<%@ page language="java" contentType="text/html; charset=UTF-8" %>

<!DOCTYPE html>
<html>
<head>
    <title>Student Portal</title>
</head>
<body>

    <div class="container">
        <h1>Welcome to Student Portal!</h1>
        <p>This is my first JSP Web Application.</p>
    </div>

    <%
        response.sendRedirect("login.jsp");
    %>

</body>
</html>
