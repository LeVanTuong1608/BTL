package com.example.myapp.library.repository;

import com.example.myapp.library.database.DatabaseConnection;
import com.example.myapp.library.model.User;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Optional;

public class UserRepository {
    public Optional<User> login(String username, String password) {
        String sql = "SELECT u.*, r.name as role_name FROM users u JOIN roles r ON u.role_id = r.id WHERE u.username = ? AND u.password = ?";
        try (Connection connection = DatabaseConnection.getInstance().getConnection();
                PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, username);
            statement.setString(2, password);
            try (ResultSet rs = statement.executeQuery()) {
                if (rs.next()) {
                    User user = new User();
                    user.setId(rs.getInt("id"));
                    user.setUsername(rs.getString("username"));
                    user.setPassword(rs.getString("password"));
                    user.setRole(rs.getString("role_name"));
                    user.setFullName(rs.getString("full_name"));
                    return Optional.of(user);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Lỗi khi đăng nhập", e);
        }
        return Optional.empty();
    }

    public boolean register(String username, String password, String fullName, String email, String phone) {
        String checkUsernameSql = "SELECT 1 FROM users WHERE username = ?";
        String checkEmailSql = "SELECT 1 FROM users WHERE email = ?";
        String insertSql = "INSERT INTO users (username, password, full_name, email, phone, role_id) VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection connection = DatabaseConnection.getInstance().getConnection()) {
            // Kiểm tra username đã tồn tại chưa
            try (PreparedStatement checkStatement = connection.prepareStatement(checkUsernameSql)) {
                checkStatement.setString(1, username);
                try (ResultSet rs = checkStatement.executeQuery()) {
                    if (rs.next()) {
                        return false;
                    }
                }
            }

            // Kiểm tra email đã tồn tại chưa
            try (PreparedStatement checkEmailStmt = connection.prepareStatement(checkEmailSql)) {
                checkEmailStmt.setString(1, email);
                try (ResultSet rs = checkEmailStmt.executeQuery()) {
                    if (rs.next()) {
                        throw new RuntimeException("Email đã được sử dụng bởi tài khoản khác");
                    }
                }
            }

            try (PreparedStatement insertStatement = connection.prepareStatement(insertSql)) {
                insertStatement.setString(1, username);
                insertStatement.setString(2, password);
                insertStatement.setString(3, fullName);
                insertStatement.setString(4, email);
                insertStatement.setString(5, phone);
                insertStatement.setInt(6, 3); // READER role
                return insertStatement.executeUpdate() > 0;
            }
        } catch (SQLException e) {
            String msg = e.getMessage();
            if (msg != null && msg.contains("Duplicate entry")) {
                if (msg.contains("username")) {
                    throw new RuntimeException("Tên đăng nhập đã tồn tại");
                } else if (msg.contains("email")) {
                    throw new RuntimeException("Email đã được sử dụng bởi tài khoản khác");
                }
            }
            throw new RuntimeException("Lỗi khi đăng ký tài khoản: " + e.getMessage(), e);
        }
    }
}
