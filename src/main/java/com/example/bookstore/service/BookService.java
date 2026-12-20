package com.example.bookstore.service;

import com.example.bookstore.dto.BookRequest;
import com.example.bookstore.entity.Book;
import com.example.bookstore.exception.ResourceNotFoundException;
import com.example.bookstore.repository.BookRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {

    private final BookRepository bookRepository;
    private final CategoryService categoryService;
    private final AuthorService authorService;

    public BookService(BookRepository bookRepository,
                       CategoryService categoryService,
                       AuthorService authorService) {
        this.bookRepository = bookRepository;
        this.categoryService = categoryService;
        this.authorService = authorService;
    }

    public List<Book> getAll(String title, Long categoryId, Long authorId) {
        if (title != null && !title.isBlank()) {
            return bookRepository.findByTitleContainingIgnoreCase(title);
        }
        if (categoryId != null) {
            return bookRepository.findByCategoryId(categoryId);
        }
        if (authorId != null) {
            return bookRepository.findByAuthorId(authorId);
        }
        return bookRepository.findAll();
    }

    public Book getById(Long id) {
        return bookRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Khong tim thay sach co id = " + id));
    }

    public Book create(BookRequest req) {
        Book book = new Book();
        apply(book, req);
        return bookRepository.save(book);
    }

    public Book update(Long id, BookRequest req) {
        Book book = getById(id);
        apply(book, req);
        return bookRepository.save(book);
    }

    public void delete(Long id) {
        bookRepository.delete(getById(id));
    }

    private void apply(Book book, BookRequest req) {
        book.setTitle(req.getTitle());
        book.setQuantity(req.getQuantity());
        book.setAuthor(authorService.getById(req.getAuthorId()));
        book.setCategory(categoryService.getById(req.getCategoryId()));
    }
}
