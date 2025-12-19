<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="com.klef.jfsd.expense.model.User" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>

<%
    User user = (User) session.getAttribute("user");
    if (user == null) {
        response.sendRedirect("/");
        return;
    }
%>

<!DOCTYPE html>
<html>
<head>
    <title>Dashboard</title>
</head>
<body>

<h2>Welcome, <%= user.getName() %></h2>

<ul>
    <li><a href="creategroup">Create Group</a></li>
    <li><a href="viewgroups">View Groups</a></li>
    <li><a href="addexpense">Add Expense</a></li>
    <li><a href="viewbalances">View Balances</a></li>
    <li><a href="logout">Logout</a></li>
</ul>

<hr/>

<h3>All Users</h3>

<c:if test="${empty users}">
    <p>No users available</p>
</c:if>

<c:if test="${not empty users}">
<table border="1">
    <tr>
        <th>ID</th>
        <th>Name</th>
        <th>Email</th>
    </tr>

    <c:forEach var="u" items="${users}">
        <tr>
            <td>${u.id}</td>
            <td>${u.name}</td>
            <td>${u.email}</td>
        </tr>
    </c:forEach>
</table>
</c:if>

</body>
</html>
