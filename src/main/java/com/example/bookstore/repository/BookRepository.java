package com.example.bookstore.repository;

import com.example.bookstore.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BookRepository extends JpaRepository<Book, Long> {
    List<Book> findByTitleContainingIgnoreCase(String title);
    List<Book> findByCategoryId(Long categoryId);
    List<Book> findByAuthorId(Long authorId);
    boolean existsByCategoryId(Long categoryId);
    boolean existsByAuthorId(Long authorId);
}
