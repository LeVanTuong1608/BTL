package com.example.myapp.library.service;

import com.example.myapp.library.model.Book;
import com.example.myapp.library.repository.BookRepository;
import com.example.myapp.library.repository.BorrowTicketRepository;
import com.example.myapp.library.repository.ReaderRepository;

import java.util.List;

public class StatisticsService {
    private final BookRepository bookRepository = new BookRepository();
    private final ReaderRepository readerRepository = new ReaderRepository();
    private final BorrowTicketRepository borrowTicketRepository = new BorrowTicketRepository();

    public int getBookCount() {
        return bookRepository.findAll().size();
    }

    public int getBorrowingBookCount() {
        return (int) borrowTicketRepository.findAll().stream()
                .filter(ticket -> "BORROWING".equalsIgnoreCase(ticket.getStatus()))
                .count();
    }

    public int getReaderCount() {
        return readerRepository.findAll().size();
    }

    public int getAvailableBookCount() {
        return (int) bookRepository.findAll().stream()
                .filter(book -> book.getQuantity() > 0)
                .count();
    }

    public int getOutOfStockBookCount() {
        return (int) bookRepository.findAll().stream()
                .filter(book -> book.getQuantity() <= 0)
                .count();
    }

    public int getOverdueTicketCount() {
        return (int) borrowTicketRepository.findAll().stream()
                .filter(ticket -> "BORROWING".equalsIgnoreCase(ticket.getStatus())
                        && ticket.getDueDate() != null
                        && ticket.getDueDate().isBefore(java.time.LocalDate.now()))
                .count();
    }

    public int getReturnedTicketCount() {
        return (int) borrowTicketRepository.findAll().stream()
                .filter(ticket -> "RETURNED".equalsIgnoreCase(ticket.getStatus()))
                .count();
    }
}
