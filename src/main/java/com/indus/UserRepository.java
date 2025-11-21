package com.indus;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UserRepository {

    // PreparedStatement Example (INSERT)
    public void addUser(String name, String email) {
        String sql = "INSERT INTO users(name, email) VALUES(?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, name);
            stmt.setString(2, email);

            stmt.executeUpdate();
            System.out.println("User added successfully!");

        } catch (SQLException e) {
            System.err.println("SQL EXCEPTION during INSERT: " + e.getMessage());
        }
    }

    // Statement Example (Simple SELECT)
    public List<String> getAllUsers() {
        List<String> users = new ArrayList<>();
        String sql = "SELECT * FROM users";

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            // ResultSet Example
            while (rs.next()) {
                String row = rs.getInt("id") + " - " +
                             rs.getString("name") + " - " +
                             rs.getString("email");
                users.add(row);
            }

        } catch (SQLException e) {
            System.err.println("SQL EXCEPTION during SELECT: " + e.getMessage());
        }

        return users;
    }
}
