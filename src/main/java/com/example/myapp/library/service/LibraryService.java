package com.example.myapp.library.service;

import com.example.myapp.library.model.Book;
import com.example.myapp.library.repository.BookRepository;
import com.example.myapp.library.validator.ValidationUtil;

import java.util.List;

public class LibraryService {
    private final BookRepository bookRepository = new BookRepository();

    public Book addBook(Book book) {
        ValidationUtil.requireNotBlank(book.getCode(), "Mã sách");
        ValidationUtil.requireNotBlank(book.getTitle(), "Tên sách");
        ValidationUtil.requirePositiveNumber(book.getQuantity(), "Số lượng");
        if (bookRepository.existsByCode(book.getCode())) {
            throw new RuntimeException("Mã sách đã tồn tại");
        }
        return bookRepository.save(book);
    }

    public boolean updateBook(Book book) {
        return bookRepository.update(book);
    }

    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    public boolean deleteBook(int id) {
        return bookRepository.deleteById(id);
    }
}
