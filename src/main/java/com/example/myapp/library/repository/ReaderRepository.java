package com.example.myapp.library.repository;

import com.example.myapp.library.database.DatabaseConnection;
import com.example.myapp.library.model.Reader;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ReaderRepository implements CrudRepository<Reader, Integer> {
    @Override
    public Reader save(Reader entity) {
        String sql = "INSERT INTO readers (code, full_name, email, phone, address) VALUES (?, ?, ?, ?, ?)";
        try (Connection connection = DatabaseConnection.getInstance().getConnection();
                PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, entity.getCode());
            statement.setString(2, entity.getName());
            statement.setString(3, entity.getEmail());
            statement.setString(4, entity.getPhone());
            statement.setString(5, "");
            statement.executeUpdate();
            return entity;
        } catch (SQLException e) {
            throw new RuntimeException("Lỗi khi lưu độc giả", e);
        }
    }

    @Override
    public Optional<Reader> findById(Integer id) {
        String sql = "SELECT * FROM readers WHERE id = ?";
        try (Connection connection = DatabaseConnection.getInstance().getConnection();
                PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            try (ResultSet rs = statement.executeQuery()) {
                if (rs.next()) {
                    Reader reader = new Reader();
                    reader.setId(rs.getInt("id"));
                    reader.setCode(rs.getString("code"));
                    reader.setName(rs.getString("full_name"));
                    reader.setEmail(rs.getString("email"));
                    reader.setPhone(rs.getString("phone"));
                    return Optional.of(reader);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Lỗi khi tìm độc giả", e);
        }
        return Optional.empty();
    }

    @Override
    public List<Reader> findAll() {
        List<Reader> readers = new ArrayList<>();
        String sql = "SELECT * FROM readers";
        try (Connection connection = DatabaseConnection.getInstance().getConnection();
                PreparedStatement statement = connection.prepareStatement(sql);
                ResultSet rs = statement.executeQuery()) {
            while (rs.next()) {
                Reader reader = new Reader();
                reader.setId(rs.getInt("id"));
                reader.setCode(rs.getString("code"));
                reader.setName(rs.getString("full_name"));
                reader.setEmail(rs.getString("email"));
                reader.setPhone(rs.getString("phone"));
                readers.add(reader);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Lỗi khi lấy danh sách độc giả", e);
        }
        return readers;
    }

    public boolean update(Reader entity) {
        String sql = "UPDATE readers SET code = ?, full_name = ?, email = ?, phone = ? WHERE id = ?";
        try (Connection connection = DatabaseConnection.getInstance().getConnection();
                PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, entity.getCode());
            statement.setString(2, entity.getName());
            statement.setString(3, entity.getEmail());
            statement.setString(4, entity.getPhone());
            statement.setInt(5, entity.getId());
            return statement.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException("Lỗi khi cập nhật độc giả", e);
        }
    }

    @Override
    public boolean deleteById(Integer id) {
        String sql = "DELETE FROM readers WHERE id = ?";
        try (Connection connection = DatabaseConnection.getInstance().getConnection();
                PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            return statement.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException("Lỗi khi xóa độc giả", e);
        }
    }
}
