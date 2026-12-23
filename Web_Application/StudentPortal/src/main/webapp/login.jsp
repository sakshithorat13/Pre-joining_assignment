
<%@ page contentType="text/html;charset=UTF-8" %>

<!DOCTYPE html>
<html>
<head>

    <title>Student Login</title>

    <link rel="stylesheet" href="css/style.css">

</head>

<body>

<div class="container">

    <h2>Student Login</h2>

    <% if ("1".equals(request.getParameter("error"))) { %>

        <p class="error">
            Invalid email or password!
        </p>

    <% } %>

    <% if ("1".equals(request.getParameter("registered"))) { %>

        <p class="success">
            Registration successful! Please login.
        </p>

    <% } %>

    <form action="login" method="post"
          onsubmit="return validateLogin()">

        <label>Email:</label>

        <input type="email"
               id="email"
               name="email"
               placeholder="Enter your email">

        <label>Password:</label>

        <input type="password"
               id="password"
               name="password"
               placeholder="Enter your password">

        <button type="submit">Login</button>

    </form>

    <p>
        New student?
        <a href="register.jsp">Register Here</a>
    </p>

</div>

<script>

function validateLogin() {

    let email = document.getElementById("email").value;

    let password = document.getElementById("password").value;

    if (email.trim() === "" || password === "") {

        alert("Please enter all details!");

        return false;
    }

    return true;

}

</script>

</body>
</html>
