<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>Search Result</title>
</head>
<body>
    <c:if test="${not empty error}">
        <h3 style="color:red">${error}</h3>
    </c:if>

    <c:if test="${notFound}">
        <h3 style="color:red">No student found with ID: ${searchedId}</h3>
    </c:if>

    <c:if test="${not empty student}">
        <h2>Student Result Details</h2>
        <table border="1" cellpadding="6">
            <tr><th>ID</th><td>${student.studentId}</td></tr>
            <tr><th>Name</th><td>${student.name}</td></tr>
            <tr><th>Class</th><td>${student.className}</td></tr>
            <tr><th>Maths</th><td>${student.mathMarks}</td></tr>
            <tr><th>Science</th><td>${student.scienceMarks}</td></tr>
            <tr><th>English</th><td>${student.englishMarks}</td></tr>
            <tr><th>Hindi</th><td>${student.hindiMarks}</td></tr>
            <tr><th>SST</th><td>${student.sstMarks}</td></tr>
            <tr><th>Total</th><td>${student.totalMarks}</td></tr>
            <tr><th>Percentage</th><td>${student.percentage}%</td></tr>
            <tr><th>Grade</th><td>${student.grade}</td></tr>
        </table>
        <br>
        <a href="${pageContext.request.contextPath}/excel?id=${student.studentId}">Download Excel for This Student</a>
    </c:if>

    <br><br>
    <a href="${pageContext.request.contextPath}/searchForm">Search Another Student</a> |
    <a href="${pageContext.request.contextPath}/home">Back to Home</a>
</body>
</html>