<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.*, com.hostelease.model.Student" %>
<html>
<head><title>Manage Students</title></head>

<h2>Add Student</h2>

<form action="${pageContext.request.contextPath}/StudentServlet" method="post">
    Name: <input type="text" name="name" required><br>
    Email: <input type="email" name="email" required><br>
    Gender: <input type="text" name="gender" required><br>
    Contact: <input type="text" name="contact" required><br>
    <button type="submit">Add Student</button>
</form>

<h2>Student List</h2>
<%
    List<Student> list = (List<Student>) request.getAttribute("studentList");
    if (list != null) {
        for (Student s : list) {
%>
        <p><%= s.getStudentId() %> - <%= s.getName() %> - <%= s.getEmail() %></p>
<%
        }
    }
%>

<a href="${pageContext.request.contextPath}/jsp/adminHome.jsp">Back to Home</a>

</html>
