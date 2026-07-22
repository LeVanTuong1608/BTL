package com.example.myapp.library.repository;

import com.example.myapp.library.database.DatabaseConnection;
import com.example.myapp.library.model.Publisher;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class PublisherRepository implements CrudRepository<Publisher, Integer> {
    @Override
    public Publisher save(Publisher entity) {
        String sql = "INSERT INTO publishers (name, address, phone) VALUES (?, ?, ?)";
        try (Connection connection = DatabaseConnection.getInstance().getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, entity.getName());
            statement.setString(2, entity.getAddress());
            statement.setString(3, entity.getPhone());
            statement.executeUpdate();
            return entity;
        } catch (SQLException e) {
            throw new RuntimeException("Lỗi khi lưu nhà xuất bản", e);
        }
    }

    @Override
    public Optional<Publisher> findById(Integer id) {
        String sql = "SELECT * FROM publishers WHERE id = ?";
        try (Connection connection = DatabaseConnection.getInstance().getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            try (ResultSet rs = statement.executeQuery()) {
                if (rs.next()) {
                    Publisher publisher = new Publisher();
                    publisher.setId(rs.getInt("id"));
                    publisher.setName(rs.getString("name"));
                    publisher.setAddress(rs.getString("address"));
                    publisher.setPhone(rs.getString("phone"));
                    return Optional.of(publisher);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Lỗi khi tìm nhà xuất bản", e);
        }
        return Optional.empty();
    }

    @Override
    public List<Publisher> findAll() {
        List<Publisher> publishers = new ArrayList<>();
        String sql = "SELECT * FROM publishers";
        try (Connection connection = DatabaseConnection.getInstance().getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet rs = statement.executeQuery()) {
            while (rs.next()) {
                Publisher publisher = new Publisher();
                publisher.setId(rs.getInt("id"));
                publisher.setName(rs.getString("name"));
                publisher.setAddress(rs.getString("address"));
                publisher.setPhone(rs.getString("phone"));
                publishers.add(publisher);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Lỗi khi lấy danh sách nhà xuất bản", e);
        }
        return publishers;
    }

    public boolean update(Publisher entity) {
        String sql = "UPDATE publishers SET name = ?, address = ?, phone = ? WHERE id = ?";
        try (Connection connection = DatabaseConnection.getInstance().getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, entity.getName());
            statement.setString(2, entity.getAddress());
            statement.setString(3, entity.getPhone());
            statement.setInt(4, entity.getId());
            return statement.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException("Lỗi khi cập nhật nhà xuất bản", e);
        }
    }

    @Override
    public boolean deleteById(Integer id) {
        String sql = "DELETE FROM publishers WHERE id = ?";
        try (Connection connection = DatabaseConnection.getInstance().getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            return statement.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException("Lỗi khi xóa nhà xuất bản", e);
        }
    }
}
