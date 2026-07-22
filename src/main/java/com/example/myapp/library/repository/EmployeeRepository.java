package com.example.myapp.library.repository;

import com.example.myapp.library.database.DatabaseConnection;
import com.example.myapp.library.model.Employee;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class EmployeeRepository implements CrudRepository<Employee, Integer> {
    @Override
    public Employee save(Employee entity) {
        String sql = "INSERT INTO employees (code, full_name, email, phone, position) VALUES (?, ?, ?, ?, ?)";
        try (Connection connection = DatabaseConnection.getInstance().getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, entity.getCode());
            statement.setString(2, entity.getName());
            statement.setString(3, entity.getEmail());
            statement.setString(4, entity.getPhone());
            statement.setString(5, entity.getPosition());
            statement.executeUpdate();
            return entity;
        } catch (SQLException e) {
            throw new RuntimeException("Lỗi khi lưu nhân viên", e);
        }
    }

    @Override
    public Optional<Employee> findById(Integer id) {
        String sql = "SELECT * FROM employees WHERE id = ?";
        try (Connection connection = DatabaseConnection.getInstance().getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            try (ResultSet rs = statement.executeQuery()) {
                if (rs.next()) {
                    Employee employee = new Employee();
                    employee.setId(rs.getInt("id"));
                    employee.setCode(rs.getString("code"));
                    employee.setName(rs.getString("full_name"));
                    employee.setEmail(rs.getString("email"));
                    employee.setPhone(rs.getString("phone"));
                    employee.setPosition(rs.getString("position"));
                    return Optional.of(employee);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Lỗi khi tìm nhân viên", e);
        }
        return Optional.empty();
    }

    @Override
    public List<Employee> findAll() {
        List<Employee> employees = new ArrayList<>();
        String sql = "SELECT * FROM employees";
        try (Connection connection = DatabaseConnection.getInstance().getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet rs = statement.executeQuery()) {
            while (rs.next()) {
                Employee employee = new Employee();
                employee.setId(rs.getInt("id"));
                employee.setCode(rs.getString("code"));
                employee.setName(rs.getString("full_name"));
                employee.setEmail(rs.getString("email"));
                employee.setPhone(rs.getString("phone"));
                employee.setPosition(rs.getString("position"));
                employees.add(employee);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Lỗi khi lấy danh sách nhân viên", e);
        }
        return employees;
    }

    @Override
    public boolean deleteById(Integer id) {
        String sql = "DELETE FROM employees WHERE id = ?";
        try (Connection connection = DatabaseConnection.getInstance().getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            return statement.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException("Lỗi khi xóa nhân viên", e);
        }
    }
}
