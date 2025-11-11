/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.hostelease.servlet;

import com.hostelease.dao.RoomDAO;
import com.hostelease.model.Room;
import java.io.IOException;
import java.util.List;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/RoomServlet")
public class RoomServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String roomNumber = request.getParameter("roomNo");
        int capacity = Integer.parseInt(request.getParameter("capacity"));
        int occupied = 0; // default

        Room r = new Room();
        r.setRoomNumber(roomNumber);
        r.setCapacity(capacity);
        r.setOccupied(occupied);

        RoomDAO dao = new RoomDAO();
        boolean added = dao.addRoom(r);

        if (added) {
            response.sendRedirect("jsp/rooms.jsp");
        } else {
            response.getWriter().println("Room not added");
        }
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        RoomDAO dao = new RoomDAO();
        List<Room> rooms = dao.getAllRooms();
        request.setAttribute("roomList", rooms);
        RequestDispatcher rd = request.getRequestDispatcher("jsp/rooms.jsp");
        rd.forward(request, response);
    }
}

