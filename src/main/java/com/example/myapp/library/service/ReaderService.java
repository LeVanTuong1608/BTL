package com.example.myapp.library.service;

import com.example.myapp.library.model.Reader;
import com.example.myapp.library.repository.ReaderRepository;
import com.example.myapp.library.validator.ValidationUtil;

import java.util.List;

public class ReaderService {
    private final ReaderRepository readerRepository = new ReaderRepository();

    public Reader addReader(Reader reader) {
        ValidationUtil.requireNotBlank(reader.getName(), "Tên độc giả");
        return readerRepository.save(reader);
    }

    public boolean updateReader(Reader reader) {
        return readerRepository.update(reader);
    }

    public List<Reader> getAllReaders() {
        return readerRepository.findAll();
    }

    public boolean deleteReader(int id) {
        return readerRepository.deleteById(id);
    }
}
