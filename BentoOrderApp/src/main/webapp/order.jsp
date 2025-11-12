<%@ page contentType="text/html; charset=UTF-8" %>
<%
    String employeeId = (String) session.getAttribute("employeeId");
    if (employeeId == null) {
        response.sendRedirect("login.jsp");
        return;
    }
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>お弁当注文</title>
</head>
<body>
<h2>社員ID: <%= employeeId %> のお弁当注文</h2>

<form action="order" method="post">
    <label>
        <input type="radio" name="order" value="yes" required>
        注文する
    </label><br>
    <label>
        <input type="radio" name="order" value="no" required>
        注文しない
    </label><br><br>
    <input type="submit" value="送信">
</form>

<p><a href="summary.jsp">集計を見る</a></p>
<p><a href="logout">ログアウト</a></p>


</body>
</html>
