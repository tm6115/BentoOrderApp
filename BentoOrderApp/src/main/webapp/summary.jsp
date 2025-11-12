<%@ page contentType="text/html; charset=UTF-8" %>
<%@ page import="java.util.Map" %>
<%@ page import="bento.OrderServlet" %>
<%
    if (session.getAttribute("employeeId") == null) {
        response.sendRedirect("login.jsp");
        return;
    }

    Map<String, String> orders = OrderServlet.getOrders();
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>お弁当集計</title>
</head>
<body>
<h2>今日のお弁当集計（100人分）</h2>
<table border="1">
    <tr>
        <th>社員ID</th>
        <th>注文</th>
    </tr>
    <% 
        for (int i = 1; i <= 100; i++) {
            String id = String.format("%04d", i);
    %>
    <tr>
        <td><%= id %></td>
        <td><%= orders.get(id) %></td>
    </tr>
    <% } %>
</table>
</body>
</html>
