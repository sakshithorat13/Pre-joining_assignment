
<%@ page contentType="text/html;charset=UTF-8" %>

<!DOCTYPE html>
<html>
<head>

    <title>Student Registration</title>

    <link rel="stylesheet" href="css/style.css">

</head>

<body>

<div class="container">

    <h2>Student Registration</h2>

    <% String error = request.getParameter("error"); %>

    <% if ("empty".equals(error)) { %>

        <p class="error">All fields are required!</p>

    <% } else if ("short".equals(error)) { %>

        <p class="error">Password must have at least 6 characters!</p>

    <% } else if ("exists".equals(error)) { %>

        <p class="error">Email already registered!</p>

    <% } %>

    <form action="register" method="post"
          onsubmit="return validateRegister()">

        <label>Student Name:</label>

        <input type="text"
               id="name"
               name="name"
               placeholder="Enter your name">

        <label>Email:</label>

        <input type="email"
               id="email"
               name="email"
               placeholder="Enter your email">

        <label>Password:</label>

        <input type="password"
               id="password"
               name="password"
               placeholder="Create password">

        <label>Confirm Password:</label>

        <input type="password"
               id="confirmPassword"
               placeholder="Confirm password">

        <button type="submit">Register</button>

    </form>

    <p>
        Already registered?
        <a href="login.jsp">Login Here</a>
    </p>

</div>

<script>

function validateRegister() {

    let name = document.getElementById("name").value;

    let email = document.getElementById("email").value;

    let password = document.getElementById("password").value;

    let confirm = document.getElementById("confirmPassword").value;

    if (name.trim() === "" || email.trim() === "" ||
        password === "" || confirm === "") {

        alert("All fields are required!");

        return false;
    }

    if (password.length < 6) {

        alert("Password must contain at least 6 characters!");

        return false;
    }

    if (password !== confirm) {

        alert("Passwords do not match!");

        return false;
    }

    return true;

}

</script>

</body>
</html>
