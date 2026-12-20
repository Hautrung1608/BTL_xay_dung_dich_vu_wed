package com.example.bookstore.service;

import com.example.bookstore.entity.Publisher;
import com.example.bookstore.exception.ResourceNotFoundException;
import com.example.bookstore.repository.PublisherRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PublisherService {

    private final PublisherRepository publisherRepository;

    public PublisherService(PublisherRepository publisherRepository) {
        this.publisherRepository = publisherRepository;
    }

    public List<Publisher> getAll(String name) {
        if (name != null && !name.isBlank()) {
            return publisherRepository.findByNameContainingIgnoreCase(name);
        }
        return publisherRepository.findAll();
    }

    public Publisher getById(Long id) {
        return publisherRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Khong tim thay nha xuat ban co id = " + id));
    }

    public Publisher create(Publisher publisher) {
        publisher.setId(null);
        return publisherRepository.save(publisher);
    }

    public Publisher update(Long id, Publisher data) {
        Publisher publisher = getById(id);
        publisher.setName(data.getName());
        publisher.setEmail(data.getEmail());
        return publisherRepository.save(publisher);
    }

    public void delete(Long id) {
        publisherRepository.delete(getById(id));
    }
}
