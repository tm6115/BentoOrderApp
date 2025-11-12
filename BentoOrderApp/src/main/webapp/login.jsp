<%@ page contentType="text/html; charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>ログイン</title>
</head>
<body>
<h2>社員ログイン</h2>

<form action="login" method="post">
    社員ID: <input type="text" name="employeeId" required><br><br>
    パスワード: <input type="password" name="password" required><br><br>
    <input type="submit" value="ログイン">
</form>

<% 
    String error = (String) request.getAttribute("error");
    if (error != null) {
%>
<p style="color:red;"><%= error %></p>
<%
    }
%>

</body>
</html>
