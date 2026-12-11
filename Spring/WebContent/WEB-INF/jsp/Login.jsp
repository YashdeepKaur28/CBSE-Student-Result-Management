<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>Login</title>
</head>
<body>
    <h2>Login to CBSE Student Result Management</h2>

    <c:if test="${registered}">
        <p style="color:green">Registration successful! Please log in below.</p>
    </c:if>

    <c:if test="${not empty error}">
        <h3 style="color:red">${error}</h3>
    </c:if>

    <form action="${pageContext.request.contextPath}/login" method="post">
        UserName: <input type="text" name="username" value="${savedUsername}" required><br><br>
        Password: <input type="password" name="password" value="${savedPassword}" required><br><br>
        <input type="checkbox" name="remember" value="yes" ${rememberChecked ? 'checked' : ''}> Remember Me<br><br>
        <input type="submit" value="Login">
    </form>
    <br>
    <a href="${pageContext.request.contextPath}/register">New User? Register here</a>
</body>
</html>