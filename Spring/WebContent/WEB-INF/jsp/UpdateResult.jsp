<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>Update Result</title>
</head>
<body>
    <c:if test="${not empty error}">
        <h3 style="color:red">${error}</h3>
    </c:if>
    <c:if test="${success}">
        <h3 style="color:green">Student ID ${id} updated successfully!</h3>
        <p>Total Marks: ${total}</p>
        <p>Percentage: ${percentage}%</p>
        <p>Grade: ${grade}</p>
    </c:if>
    <c:if test="${not success and empty error}">
        <h3 style="color:red">No student found with ID ${id}.</h3>
    </c:if>
    <br>
    <a href="${pageContext.request.contextPath}/updateForm">Update Another Student</a> |
    <a href="${pageContext.request.contextPath}/home">Back to Home</a>
</body>
</html>