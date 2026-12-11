<%@ page contentType="text/html; charset=UTF-8" %>
<html>
<head>
    <title>Registration Error</title>
</head>
<body>
    <h3 style="color:red">Registration failed! Username may already exist.</h3>
    <a href="${pageContext.request.contextPath}/register">Try Again</a> |
    <a href="${pageContext.request.contextPath}/login">Back to Login</a>
</body>
</html>