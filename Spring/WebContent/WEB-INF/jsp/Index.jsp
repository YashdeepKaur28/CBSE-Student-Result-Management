<%@ page contentType="text/html; charset=UTF-8" %>
<html>
<head><title>CBSE Student Result Management</title></head>
<body>
    <h2>CBSE Student Result Management</h2>
    <p>Welcome, <b>${sessionScope.loggedInUser}</b> | <a href="${pageContext.request.contextPath}/logout">Logout</a></p>
    <ul>
        <li><a href="${pageContext.request.contextPath}/addForm">Add Student Result</a></li>
        <li><a href="${pageContext.request.contextPath}/updateForm">Update Student Marks</a></li>
        <li><a href="${pageContext.request.contextPath}/deleteForm">Delete Student</a></li>
        <li><a href="${pageContext.request.contextPath}/searchForm">Search Student </a></li>
        <li><a href="${pageContext.request.contextPath}/displayall">Display All Students</a></li>
        
    </ul>
</body>
</html>