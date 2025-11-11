/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.hostelease.util;

import java.sql.Connection;

public class TestDB {
    public static void main(String[] args) {
        try (Connection con = DBConnection.getConnection()) {
            if (con != null) {
                System.out.println(" Database Connected Successfully!");
            } else {
                System.out.println(" Connection Failed!");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

