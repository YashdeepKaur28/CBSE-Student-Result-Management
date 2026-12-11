<%@ page contentType="text/html; charset=UTF-8" %>
<html>
<head><title>Update Student</title></head>
<body>
    <h2>Update Student Marks</h2>
    <form action="${pageContext.request.contextPath}/update" method="post">
        Student ID: <input type="number" name="id" required><br>
        Maths: <input type="number" step="0.01" name="math" required><br>
        Science: <input type="number" step="0.01" name="science" required><br>
        English: <input type="number" step="0.01" name="english" required><br>
        Hindi: <input type="number" step="0.01" name="hindi" required><br>
        SST: <input type="number" step="0.01" name="sst" required><br>
        <input type="submit" value="Update Marks">
    </form>
    
    <a href="${pageContext.request.contextPath}/home">Back to Home</a>
</body>
</html>