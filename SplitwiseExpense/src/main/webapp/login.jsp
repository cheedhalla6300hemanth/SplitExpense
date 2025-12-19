<%@ page contentType="text/html;charset=UTF-8" %>
<html>
<head>
    <title>Login</title>
</head>
<body>

<h2>User Login</h2>

<form action="checklogin" method="post">
    Email: <input type="email" name="email" required /><br><br>
    Password: <input type="password" name="password" required /><br><br>

    <input type="submit" value="Login"/>
</form>

<p style="color:red;">
    ${message}
</p>

<a href="register">New User? Register</a>

</body>
</html>
