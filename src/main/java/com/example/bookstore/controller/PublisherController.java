package com.example.bookstore.controller;

import com.example.bookstore.entity.Publisher;
import com.example.bookstore.service.PublisherService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/publishers")
@CrossOrigin
public class PublisherController {

    private final PublisherService service;

    public PublisherController(PublisherService service) {
        this.service = service;
    }

    // GET /api/publishers?name=...
    @GetMapping
    public List<Publisher> getAll(@RequestParam(required = false) String name) {
        return service.getAll(name);
    }

    // GET /api/publishers/{id}
    @GetMapping("/{id}")
    public Publisher getById(@PathVariable Long id) {
        return service.getById(id);
    }

    // POST /api/publishers
    @PostMapping
    public ResponseEntity<Publisher> create(@Valid @RequestBody Publisher publisher) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(publisher));
    }

    // PUT /api/publishers/{id}
    @PutMapping("/{id}")
    public Publisher update(@PathVariable Long id, @Valid @RequestBody Publisher publisher) {
        return service.update(id, publisher);
    }

    // DELETE /api/publishers/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
