package com.example.bookstore.controller;

import com.example.bookstore.entity.Author;
import com.example.bookstore.service.AuthorService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/authors")
@CrossOrigin
public class AuthorController {

    private final AuthorService service;

    public AuthorController(AuthorService service) {
        this.service = service;
    }

    // GET /api/authors?name=...
    @GetMapping
    public List<Author> getAll(@RequestParam(required = false) String name) {
        return service.getAll(name);
    }

    // GET /api/authors/{id}
    @GetMapping("/{id}")
    public Author getById(@PathVariable Long id) {
        return service.getById(id);
    }

    // POST /api/authors
    @PostMapping
    public ResponseEntity<Author> create(@Valid @RequestBody Author author) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(author));
    }

    // PUT /api/authors/{id}
    @PutMapping("/{id}")
    public Author update(@PathVariable Long id, @Valid @RequestBody Author author) {
        return service.update(id, author);
    }

    // DELETE /api/authors/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
