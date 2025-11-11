/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.hostelease.dao;

import java.sql.*;
import com.hostelease.util.DBConnection;

public class AdminDAO {

    public boolean validateAdmin(String username, String password) {
        boolean isValid = false;
        String sql = "SELECT * FROM admin WHERE username=? AND password=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, username);
            ps.setString(2, password);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) isValid = true;

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return isValid;
    }

    public boolean validate(String username, String password) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
