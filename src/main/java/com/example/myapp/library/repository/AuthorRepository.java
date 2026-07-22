package com.example.myapp.library.repository;

import com.example.myapp.library.database.DatabaseConnection;
import com.example.myapp.library.model.Author;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class AuthorRepository implements CrudRepository<Author, Integer> {
    @Override
    public Author save(Author entity) {
        String sql = "INSERT INTO authors (name, nationality) VALUES (?, ?)";
        try (Connection connection = DatabaseConnection.getInstance().getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, entity.getName());
            statement.setString(2, entity.getNationality());
            statement.executeUpdate();
            return entity;
        } catch (SQLException e) {
            throw new RuntimeException("Lỗi khi lưu tác giả", e);
        }
    }

    @Override
    public Optional<Author> findById(Integer id) {
        String sql = "SELECT * FROM authors WHERE id = ?";
        try (Connection connection = DatabaseConnection.getInstance().getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            try (ResultSet rs = statement.executeQuery()) {
                if (rs.next()) {
                    Author author = new Author();
                    author.setId(rs.getInt("id"));
                    author.setName(rs.getString("name"));
                    author.setNationality(rs.getString("nationality"));
                    return Optional.of(author);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Lỗi khi tìm tác giả", e);
        }
        return Optional.empty();
    }

    @Override
    public List<Author> findAll() {
        List<Author> authors = new ArrayList<>();
        String sql = "SELECT * FROM authors";
        try (Connection connection = DatabaseConnection.getInstance().getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet rs = statement.executeQuery()) {
            while (rs.next()) {
                Author author = new Author();
                author.setId(rs.getInt("id"));
                author.setName(rs.getString("name"));
                author.setNationality(rs.getString("nationality"));
                authors.add(author);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Lỗi khi lấy danh sách tác giả", e);
        }
        return authors;
    }

    public boolean update(Author entity) {
        String sql = "UPDATE authors SET name = ?, nationality = ? WHERE id = ?";
        try (Connection connection = DatabaseConnection.getInstance().getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, entity.getName());
            statement.setString(2, entity.getNationality());
            statement.setInt(3, entity.getId());
            return statement.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException("Lỗi khi cập nhật tác giả", e);
        }
    }

    @Override
    public boolean deleteById(Integer id) {
        String sql = "DELETE FROM authors WHERE id = ?";
        try (Connection connection = DatabaseConnection.getInstance().getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            return statement.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException("Lỗi khi xóa tác giả", e);
        }
    }
}
