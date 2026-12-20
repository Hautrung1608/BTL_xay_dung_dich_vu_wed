package com.example.bookstore.service;

import com.example.bookstore.entity.Author;
import com.example.bookstore.exception.ConflictException;
import com.example.bookstore.exception.ResourceNotFoundException;
import com.example.bookstore.repository.AuthorRepository;
import com.example.bookstore.repository.BookRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AuthorService {

    private final AuthorRepository authorRepository;
    private final BookRepository bookRepository;

    public AuthorService(AuthorRepository authorRepository, BookRepository bookRepository) {
        this.authorRepository = authorRepository;
        this.bookRepository = bookRepository;
    }

    public List<Author> getAll(String name) {
        if (name != null && !name.isBlank()) {
            return authorRepository.findByNameContainingIgnoreCase(name);
        }
        return authorRepository.findAll();
    }

    public Author getById(Long id) {
        return authorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Khong tim thay tac gia co id = " + id));
    }

    public Author create(Author author) {
        author.setId(null);
        return authorRepository.save(author);
    }

    public Author update(Long id, Author data) {
        Author author = getById(id);
        author.setName(data.getName());
        author.setEmail(data.getEmail());
        return authorRepository.save(author);
    }

    public void delete(Long id) {
        Author author = getById(id);
        if (bookRepository.existsByAuthorId(id)) {
            throw new ConflictException("Khong the xoa: van con sach cua tac gia id = " + id);
        }
        authorRepository.delete(author);
    }
}
