<%@ page import="java.util.*, com.hostelease.model.Room" %>
<%@ page contentType="text/html;charset=UTF-8" %>
<html>
<head><title>Manage Rooms</title></head>
<body>
<h2>Add Room</h2>

<form action="${pageContext.request.contextPath}/RoomServlet" method="post">
    Room Number: <input type="text" name="roomNo" required><br>
    Capacity: <input type="number" name="capacity" required><br>
    <button type="submit">Add Room</button>
</form>

<h2>Room List</h2>
<%
    List<Room> rooms = (List<Room>) request.getAttribute("roomList");
    if (rooms != null) {
        for (Room r : rooms) {
%>
        <p><%= r.getRoomNumber() %> | Capacity: <%= r.getCapacity() %> | Occupied: <%= r.getOccupied() %></p>
<%
        }
    }
%>

<a href="${pageContext.request.contextPath}/adminHome.jsp">Back to Home</a>
</body>
</html>

