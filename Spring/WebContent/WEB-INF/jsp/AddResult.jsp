<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>Add Result</title>
</head>
<body>
    <c:if test="${not empty error}">
        <h3 style="color:red">${error}</h3>
    </c:if>
    <c:if test="${success}">
        <h3 style="color:green">${message}</h3>
    </c:if>
    <br>
    <a href="${pageContext.request.contextPath}/addForm">Add Another Student</a> |
    <a href="${pageContext.request.contextPath}/home">Back to Home</a>
</body>
</html>