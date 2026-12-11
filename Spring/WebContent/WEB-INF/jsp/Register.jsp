<%@ page contentType="text/html; charset=UTF-8" %>
<html>
<head><title>Register New User</title></head>
<body>
    <h2>Register New User</h2>
    <form action="${pageContext.request.contextPath}/register" method="post">
        Username: <input type="text" name="username" required><br><br>
        Password: <input type="password" name="password" required><br><br>
        <input type="submit" value="Register">
    </form>
    <br>
    <a href="${pageContext.request.contextPath}/login">Back to Login</a>
</body>
</html>