<%@ page contentType="text/html; charset=UTF-8" %>
<html>
<head><title>Search Student</title></head>
<body>
    <h2>Search Student by ID</h2>
    <form action="${pageContext.request.contextPath}/search" method="get">
        Student ID: <input type="number" name="id" required><br>
        <input type="submit" value="Search">
    </form>
    
    <a href="${pageContext.request.contextPath}/home">Back to Home</a>
</body>
</html>