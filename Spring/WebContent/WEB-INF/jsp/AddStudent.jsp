<%@ page contentType="text/html; charset=UTF-8" %>
<html>
<head><title>Add Student</title></head>
<body>
    <h2>Add Student Result</h2>
    <form action="${pageContext.request.contextPath}/add" method="post">
        Student ID: <input type="number" name="id" required><br>
        Name: <input type="text" name="name" required><br>
        Class: <input type="text" name="class" required><br>
        Math: <input type="number" step="0.01" name="math" required><br>
        Science: <input type="number" step="0.01" name="science" required><br>
        English: <input type="number" step="0.01" name="english" required><br>
        Hindi: <input type="number" step="0.01" name="hindi" required><br>
        SST: <input type="number" step="0.01" name="sst" required><br>
        <input type="submit" value="Add Result">
    </form>
    <br>
    <a href="${pageContext.request.contextPath}/home">Back to Home</a>
</body>
</html>