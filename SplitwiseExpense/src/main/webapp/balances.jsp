<%@ page import="java.util.List" %>
<%@ page import="com.klef.jfsd.expense.model.Balance" %>

<html>
<head>
    <title>Balances</title>
</head>
<body>

<h2>Your Balances</h2>

<table border="1">
    <tr>
        <th>From User</th>
        <th>To User</th>
        <th>Amount</th>
    </tr>

    <%
        List<Balance> balances = (List<Balance>) request.getAttribute("balances");
        if (balances != null) {
            for (Balance b : balances) {
    %>
    <tr>
        <td><%= b.getFromUser() %></td>
        <td><%= b.getToUser() %></td>
        <td><%= b.getAmount() %></td>
    </tr>
    <% } } %>
</table>

<a href="dashboard">Back</a>

</body>
</html>
