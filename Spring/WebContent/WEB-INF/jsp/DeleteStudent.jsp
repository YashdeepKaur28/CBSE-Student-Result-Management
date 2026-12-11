<%@ page contentType="text/html; charset=UTF-8" %>
<html>
<head><title>Delete Student</title></head>
<body>
    <h2>Delete Student</h2>
    <form action="${pageContext.request.contextPath}/delete" method="post">
        Student ID: <input type="number" name="id" required><br>
        <input type="submit" value="Delete Student">
    </form>
    
    <a href="${pageContext.request.contextPath}/home">Back to Home</a>
</body>
</html>