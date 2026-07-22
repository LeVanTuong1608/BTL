package com.example.myapp.library.service;

import com.example.myapp.library.model.Author;
import com.example.myapp.library.repository.AuthorRepository;
import com.example.myapp.library.validator.ValidationUtil;

import java.util.List;

public class AuthorService {
    private final AuthorRepository authorRepository = new AuthorRepository();

    public Author addAuthor(Author author) {
        ValidationUtil.requireNotBlank(author.getName(), "Tên tác giả");
        return authorRepository.save(author);
    }

    public boolean updateAuthor(Author author) {
        return authorRepository.update(author);
    }

    public List<Author> getAllAuthors() {
        return authorRepository.findAll();
    }

    public boolean deleteAuthor(int id) {
        return authorRepository.deleteById(id);
    }
}
