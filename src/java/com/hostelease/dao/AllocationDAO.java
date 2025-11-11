/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.hostelease.dao;

import java.sql.*;
import java.util.*;
import com.hostelease.model.Allocation;
import com.hostelease.util.DBConnection;

public class AllocationDAO {

    public boolean allocateRoom(Allocation a) {
        String sql = "INSERT INTO allocation(student_id, room_id, allocation_date) VALUES(?, ?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, a.getStudentId());
            ps.setInt(2, a.getRoomId());
            ps.setDate(3, a.getAllocationDate());
            return ps.executeUpdate() > 0;

        } catch (SQLException e) { e.printStackTrace(); }
        return false;
    }

    public List<Allocation> getAllAllocations() {
        List<Allocation> list = new ArrayList<>();
        String sql = "SELECT * FROM allocation";
        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Allocation a = new Allocation();
                a.setAllocationId(rs.getInt("allocation_id"));
                a.setStudentId(rs.getInt("student_id"));
                a.setRoomId(rs.getInt("room_id"));
                a.setAllocationDate(rs.getDate("allocation_date"));
                list.add(a);
            }

        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }
}
