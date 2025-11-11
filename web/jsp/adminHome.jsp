<%@ page contentType="text/html;charset=UTF-8" %>
<html>
<head><title>Admin Home</title></head>
<body>
    <h2>Welcome, ${sessionScope.adminUser}</h2>

    <h3>Manage HostelEase</h3>
    <ul>
        <li><a href="${pageContext.request.contextPath}/jsp/students.jsp">Manage Students</a></li>
        <li><a href="${pageContext.request.contextPath}/jsp/rooms.jsp">Manage Rooms</a></li>
        <li><a href="${pageContext.request.contextPath}/jsp/allocate.jsp">Allocate Rooms</a></li>
        <li><a href="${pageContext.request.contextPath}/jsp/viewAllocations.jsp">View Allocations</a></li>
        <li><a href="${pageContext.request.contextPath}/LogoutServlet">Logout</a></li>
    </ul>
</body>
</html>
