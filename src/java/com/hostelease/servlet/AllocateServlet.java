/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.hostelease.servlet;

import com.hostelease.dao.AllocationDAO;
import com.hostelease.model.Allocation;
import java.io.IOException;
import java.sql.Date;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/AllocateServlet")
public class AllocateServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int studentId = Integer.parseInt(request.getParameter("studentId"));
        int roomId = Integer.parseInt(request.getParameter("roomId"));
        Date allocationDate = new Date(System.currentTimeMillis());

        Allocation a = new Allocation();
        a.setStudentId(studentId);
        a.setRoomId(roomId);
        a.setAllocationDate(allocationDate);

        AllocationDAO dao = new AllocationDAO();
        boolean allocated = dao.allocateRoom(a);

        if (allocated) {
            response.sendRedirect("jsp/viewAllocations.jsp");
        } else {
            response.getWriter().println("Failed to allocate room");
        }
    }
}

