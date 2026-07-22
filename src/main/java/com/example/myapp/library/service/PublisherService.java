package com.example.myapp.library.service;

import com.example.myapp.library.model.Publisher;
import com.example.myapp.library.repository.PublisherRepository;
import com.example.myapp.library.validator.ValidationUtil;

import java.util.List;

public class PublisherService {
    private final PublisherRepository publisherRepository = new PublisherRepository();

    public Publisher addPublisher(Publisher publisher) {
        ValidationUtil.requireNotBlank(publisher.getName(), "Tên nhà xuất bản");
        return publisherRepository.save(publisher);
    }

    public boolean updatePublisher(Publisher publisher) {
        return publisherRepository.update(publisher);
    }

    public List<Publisher> getAllPublishers() {
        return publisherRepository.findAll();
    }

    public boolean deletePublisher(int id) {
        return publisherRepository.deleteById(id);
    }
}
