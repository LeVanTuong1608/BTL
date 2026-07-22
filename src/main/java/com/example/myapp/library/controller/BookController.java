package com.example.myapp.library.controller;

import com.example.myapp.library.service.BookService;

public class BookController {
    private final BookService bookService = new BookService();

    public void handleAddBook() {
        bookService.addBook();
    }
}
