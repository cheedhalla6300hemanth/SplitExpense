<%@ page contentType="text/html;charset=UTF-8" %>
<html>
<head>
    <title>Create Group</title>
</head>
<body>

<h2>Create Group</h2>

<form action="insertgroup" method="post">
    Group Name: <input type="text" name="name" required /><br><br>
    <input type="submit" value="Create Group"/>
</form>

<p>${message}</p>

<a href="dashboard">Back</a>

</body>
</html>
