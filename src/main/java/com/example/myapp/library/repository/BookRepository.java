package com.example.myapp.library.repository;

import com.example.myapp.library.database.DatabaseConnection;
import com.example.myapp.library.model.Book;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class BookRepository implements CrudRepository<Book, Integer> {
    @Override
    public Book save(Book entity) {
        String sql = "INSERT INTO books (code, title, author_id, category_id, publisher_id, publish_year, isbn, quantity, price, status) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection connection = DatabaseConnection.getInstance().getConnection();
                PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, entity.getCode());
            statement.setString(2, entity.getTitle());
            statement.setObject(3, entity.getAuthorId() > 0 ? entity.getAuthorId() : null, java.sql.Types.INTEGER);
            statement.setObject(4, entity.getCategoryId() > 0 ? entity.getCategoryId() : null, java.sql.Types.INTEGER);
            statement.setObject(5, entity.getPublisherId() > 0 ? entity.getPublisherId() : null,
                    java.sql.Types.INTEGER);
            statement.setObject(6, entity.getPublishYear() > 0 ? entity.getPublishYear() : null,
                    java.sql.Types.INTEGER);
            statement.setString(7, entity.getIsbn());
            statement.setInt(8, entity.getQuantity());
            statement.setDouble(9, entity.getPrice());
            statement.setString(10, "AVAILABLE");
            statement.executeUpdate();
            return entity;
        } catch (SQLException e) {
            throw new RuntimeException("Lỗi khi lưu sách", e);
        }
    }

    @Override
    public Optional<Book> findById(Integer id) {
        String sql = "SELECT * FROM books WHERE id = ?";
        try (Connection connection = DatabaseConnection.getInstance().getConnection();
                PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            try (ResultSet rs = statement.executeQuery()) {
                if (rs.next()) {
                    Book book = mapBook(rs);
                    return Optional.of(book);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Lỗi khi tìm sách", e);
        }
        return Optional.empty();
    }

    private Book mapBook(ResultSet rs) throws SQLException {
        Book book = new Book();
        book.setId(rs.getInt("id"));
        book.setCode(rs.getString("code"));
        book.setTitle(rs.getString("title"));
        book.setAuthorId(rs.getInt("author_id"));
        book.setCategoryId(rs.getInt("category_id"));
        book.setPublisherId(rs.getInt("publisher_id"));
        book.setPublishYear(rs.getInt("publish_year"));
        book.setIsbn(rs.getString("isbn"));
        book.setQuantity(rs.getInt("quantity"));
        book.setPrice(rs.getDouble("price"));
        book.setStatus(rs.getString("status"));
        return book;
    }

    @Override
    public List<Book> findAll() {
        List<Book> books = new ArrayList<>();
        String sql = "SELECT * FROM books";
        try (Connection connection = DatabaseConnection.getInstance().getConnection();
                PreparedStatement statement = connection.prepareStatement(sql);
                ResultSet rs = statement.executeQuery()) {
            while (rs.next()) {
                books.add(mapBook(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Lỗi khi lấy danh sách sách", e);
        }
        return books;
    }

    public boolean update(Book entity) {
        String sql = "UPDATE books SET code = ?, title = ?, quantity = ?, price = ? WHERE id = ?";
        try (Connection connection = DatabaseConnection.getInstance().getConnection();
                PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, entity.getCode());
            statement.setString(2, entity.getTitle());
            statement.setInt(3, entity.getQuantity());
            statement.setDouble(4, entity.getPrice());
            statement.setInt(5, entity.getId());
            return statement.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException("Lỗi khi cập nhật sách", e);
        }
    }

    public boolean existsByCode(String code) {
        String sql = "SELECT 1 FROM books WHERE code = ?";
        try (Connection connection = DatabaseConnection.getInstance().getConnection();
                PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, code);
            try (ResultSet rs = statement.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException e) {
            throw new RuntimeException("Lỗi khi kiểm tra mã sách", e);
        }
    }

    @Override
    public boolean deleteById(Integer id) {
        String sql = "DELETE FROM books WHERE id = ?";
        try (Connection connection = DatabaseConnection.getInstance().getConnection();
                PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            return statement.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException("Lỗi khi xóa sách", e);
        }
    }
}
