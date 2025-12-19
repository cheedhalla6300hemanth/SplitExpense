<%@ page import="java.util.List" %>
<%@ page import="com.klef.jfsd.expense.model.Group" %>

<html>
<head>
    <title>Your Groups</title>
</head>
<body>

<h2>Groups</h2>

<table border="1">
    <tr>
        <th>ID</th>
        <th>Name</th>
    </tr>

    <%
        List<Group> groups = (List<Group>) request.getAttribute("groups");
        if (groups != null) {
            for (Group g : groups) {
    %>
    <tr>
        <td><%= g.getId() %></td>
        <td><%= g.getName() %></td>
    </tr>
    <% } } %>
</table>

<a href="dashboard">Back</a>

</body>
</html>
