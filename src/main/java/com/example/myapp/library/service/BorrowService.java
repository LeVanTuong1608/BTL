package com.example.myapp.library.service;

import com.example.myapp.library.model.Book;
import com.example.myapp.library.model.BorrowTicket;
import com.example.myapp.library.repository.BookRepository;
import com.example.myapp.library.repository.BorrowTicketRepository;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

public class BorrowService {
    private final BorrowTicketRepository borrowTicketRepository = new BorrowTicketRepository();
    private final BookRepository bookRepository = new BookRepository();

    public BorrowTicket borrowBook(int readerId, int employeeId, String ticketCode, int bookId) {
        if (ticketCode == null || ticketCode.trim().isEmpty()) {
            throw new RuntimeException("Mã phiếu không được để trống");
        }

        Book book = bookRepository.findById(bookId).orElseThrow(() -> new RuntimeException("Không tìm thấy sách"));
        if (book.getQuantity() <= 0) {
            throw new RuntimeException("Sách đã hết số lượng");
        }

        BorrowTicket ticket = new BorrowTicket();
        ticket.setTicketCode(ticketCode.trim());
        ticket.setReaderId(readerId);
        ticket.setEmployeeId(employeeId);
        ticket.setBorrowDate(LocalDate.now());
        ticket.setDueDate(LocalDate.now().plusDays(7));
        ticket.setStatus("BORROWING");
        ticket.setFineAmount(0);
        borrowTicketRepository.save(ticket);

        book.setQuantity(book.getQuantity() - 1);
        bookRepository.update(book);
        return ticket;
    }

    public double calculateFine(LocalDate returnDate, LocalDate dueDate) {
        if (returnDate == null || !returnDate.isAfter(dueDate)) {
            return 0;
        }
        long overdueDays = ChronoUnit.DAYS.between(dueDate, returnDate);
        return overdueDays * 5000;
    }

    public BorrowTicket returnBook(String ticketCode, LocalDate returnDate) {
        if (ticketCode == null || ticketCode.trim().isEmpty()) {
            throw new RuntimeException("Mã phiếu không được để trống");
        }

        BorrowTicket ticket = borrowTicketRepository.findAll().stream()
                .filter(item -> ticketCode.trim().equalsIgnoreCase(item.getTicketCode()))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Không tìm thấy phiếu mượn"));
        if ("RETURNED".equalsIgnoreCase(ticket.getStatus())) {
            throw new RuntimeException("Phiếu này đã được trả trước đó");
        }

        if (returnDate == null) {
            throw new RuntimeException("Ngày trả không được để trống");
        }

        ticket.setReturnDate(returnDate);
        ticket.setStatus("RETURNED");
        ticket.setFineAmount(calculateFine(returnDate, ticket.getDueDate()));
        borrowTicketRepository.update(ticket);

        return ticket;
    }

    public List<BorrowTicket> getAllBorrowTickets() {
        return borrowTicketRepository.findAll();
    }
}
