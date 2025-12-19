<%@ page contentType="text/html;charset=UTF-8" %>
<html>
<head>
    <title>Add Expense</title>
</head>
<body>

<h2>Add Expense</h2>

<form action="insertexpense" method="post">
    Group ID: <input type="number" name="groupId" required /><br><br>
    Amount: <input type="number" step="0.01" name="amount" required /><br><br>

    <input type="submit" value="Add Expense"/>
</form>

<p>${message}</p>

<a href="dashboard">Back</a>

</body>
</html>
