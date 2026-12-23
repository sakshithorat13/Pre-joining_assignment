
<%@ page contentType="text/html;charset=UTF-8" %>

<%
    String name = (String) session.getAttribute("studentName");
    String email = (String) session.getAttribute("studentEmail");

    if (name == null || email == null) {
        response.sendRedirect("login.jsp");
        return;
    }
%>

<!DOCTYPE html>
<html>
<head>
    <title>Welcome Student</title>
    <link rel="stylesheet" href="css/style.css">
</head>

<body>

<div class="container">

    <h1>Welcome!</h1>

    <h2>Hello, <%= name %></h2>

    <p>You have successfully logged in.</p>

    <p>Email: <%= email %></p>

    <a href="logout">Logout</a>

</div>

</body>
</html>
