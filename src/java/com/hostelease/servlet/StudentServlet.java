/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.hostelease.servlet;

import com.hostelease.dao.StudentDAO;
import com.hostelease.model.Student;
import java.io.IOException;
import java.util.List;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/StudentServlet")
public class StudentServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String gender = request.getParameter("gender");
        String contact = request.getParameter("contact");

        Student s = new Student();
        s.setName(name);
        s.setEmail(email);
        s.setGender(gender);
        s.setContact(contact);

        StudentDAO dao = new StudentDAO();
        boolean added = dao.addStudent(s);

        if (added) {
            response.sendRedirect("jsp/students.jsp");
        } else {
            response.getWriter().println("Failed to add student");
        }
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        StudentDAO dao = new StudentDAO();
        List<Student> list = dao.getAllStudents();
        request.setAttribute("studentList", list);
        RequestDispatcher rd = request.getRequestDispatcher("jsp/students.jsp");
        rd.forward(request, response);
    }
}
