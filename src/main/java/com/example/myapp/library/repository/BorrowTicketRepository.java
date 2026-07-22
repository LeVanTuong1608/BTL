package com.example.myapp.library.repository;

import com.example.myapp.library.database.DatabaseConnection;
import com.example.myapp.library.model.BorrowTicket;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class BorrowTicketRepository implements CrudRepository<BorrowTicket, Integer> {
    @Override
    public BorrowTicket save(BorrowTicket entity) {
        String sql = "INSERT INTO borrow_tickets (ticket_code, reader_id, employee_id, borrow_date, due_date, status, fine_amount) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection connection = DatabaseConnection.getInstance().getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, entity.getTicketCode());
            statement.setInt(2, entity.getReaderId());
            statement.setInt(3, entity.getEmployeeId());
            statement.setDate(4, Date.valueOf(entity.getBorrowDate()));
            statement.setDate(5, Date.valueOf(entity.getDueDate()));
            statement.setString(6, entity.getStatus());
            statement.setDouble(7, entity.getFineAmount());
            statement.executeUpdate();
            return entity;
        } catch (SQLException e) {
            throw new RuntimeException("Lỗi khi lưu phiếu mượn", e);
        }
    }

    @Override
    public Optional<BorrowTicket> findById(Integer id) {
        String sql = "SELECT * FROM borrow_tickets WHERE id = ?";
        try (Connection connection = DatabaseConnection.getInstance().getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            try (ResultSet rs = statement.executeQuery()) {
                if (rs.next()) {
                    BorrowTicket ticket = new BorrowTicket();
                    ticket.setId(rs.getInt("id"));
                    ticket.setTicketCode(rs.getString("ticket_code"));
                    ticket.setReaderId(rs.getInt("reader_id"));
                    ticket.setEmployeeId(rs.getInt("employee_id"));
                    ticket.setBorrowDate(rs.getDate("borrow_date").toLocalDate());
                    ticket.setDueDate(rs.getDate("due_date").toLocalDate());
                    ticket.setReturnDate(rs.getDate("return_date") != null ? rs.getDate("return_date").toLocalDate() : null);
                    ticket.setStatus(rs.getString("status"));
                    ticket.setFineAmount(rs.getDouble("fine_amount"));
                    return Optional.of(ticket);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Lỗi khi tìm phiếu mượn", e);
        }
        return Optional.empty();
    }

    @Override
    public List<BorrowTicket> findAll() {
        List<BorrowTicket> tickets = new ArrayList<>();
        String sql = "SELECT * FROM borrow_tickets";
        try (Connection connection = DatabaseConnection.getInstance().getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet rs = statement.executeQuery()) {
            while (rs.next()) {
                BorrowTicket ticket = new BorrowTicket();
                ticket.setId(rs.getInt("id"));
                ticket.setTicketCode(rs.getString("ticket_code"));
                ticket.setReaderId(rs.getInt("reader_id"));
                ticket.setEmployeeId(rs.getInt("employee_id"));
                ticket.setBorrowDate(rs.getDate("borrow_date").toLocalDate());
                ticket.setDueDate(rs.getDate("due_date").toLocalDate());
                ticket.setReturnDate(rs.getDate("return_date") != null ? rs.getDate("return_date").toLocalDate() : null);
                ticket.setStatus(rs.getString("status"));
                ticket.setFineAmount(rs.getDouble("fine_amount"));
                tickets.add(ticket);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Lỗi khi lấy danh sách phiếu mượn", e);
        }
        return tickets;
    }

    public boolean update(BorrowTicket entity) {
        String sql = "UPDATE borrow_tickets SET return_date = ?, status = ?, fine_amount = ? WHERE id = ?";
        try (Connection connection = DatabaseConnection.getInstance().getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setDate(1, entity.getReturnDate() != null ? Date.valueOf(entity.getReturnDate()) : null);
            statement.setString(2, entity.getStatus());
            statement.setDouble(3, entity.getFineAmount());
            statement.setInt(4, entity.getId());
            return statement.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException("Lỗi khi cập nhật phiếu mượn", e);
        }
    }

    @Override
    public boolean deleteById(Integer id) {
        String sql = "DELETE FROM borrow_tickets WHERE id = ?";
        try (Connection connection = DatabaseConnection.getInstance().getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            return statement.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException("Lỗi khi xóa phiếu mượn", e);
        }
    }
}
