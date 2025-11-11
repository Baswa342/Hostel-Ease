<%@ page contentType="text/html;charset=UTF-8" %>
<html>
<head><title>Allocate Room</title></head>
<body>
<h2>Allocate Room to Student</h2>

<form action="${pageContext.request.contextPath}/AllocateServlet" method="post">
    Student ID: <input type="number" name="studentId" required><br>
    Room ID: <input type="number" name="roomId" required><br>
    <button type="submit">Allocate</button>
</form>

<a href="${pageContext.request.contextPath}/adminHome.jsp">Back to Home</a>
</body>
</html>

