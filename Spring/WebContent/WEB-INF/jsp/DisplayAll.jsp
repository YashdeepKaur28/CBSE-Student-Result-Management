<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>All Students Result</title>
</head>
<body>
    <h2>All CBSE Student Results</h2>

    <c:if test="${not empty error}">
        <h3 style="color:red">${error}</h3>
    </c:if>

    <c:if test="${empty students}">
        <p>No student records found.</p>
    </c:if>

    <c:if test="${not empty students}">
        <table border="1" cellpadding="6">
            <tr>
                <th>ID</th>
                <th>Name</th>
                <th>Class</th>
                <th>Maths</th>
                <th>Science</th>
                <th>English</th>
                <th>Hindi</th>
                <th>SST</th>
                <th>Total</th>
                <th>Percentage</th>
                <th>Grade</th>
                
            </tr>
            <c:forEach var="s" items="${students}">
                <tr>
                    <td>${s.studentId}</td>
                    <td>${s.name}</td>
                    <td>${s.className}</td>
                    <td>${s.mathMarks}</td>
                    <td>${s.scienceMarks}</td>
                    <td>${s.englishMarks}</td>
                    <td>${s.hindiMarks}</td>
                    <td>${s.sstMarks}</td>
                    <td>${s.totalMarks}</td>
                    <td>${s.percentage}%</td>
                    <td>${s.grade}</td>
                      </tr>
            </c:forEach>
        </table>
        
        <a href="${pageContext.request.contextPath}/excel">Download All Results</a>
    </c:if>

    <br>
    <a href="${pageContext.request.contextPath}/home">Back to Home</a>
</body>
</html>