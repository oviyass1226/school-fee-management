package com.books;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@RestController
@RequestMapping("/api")
public class BookExtendedController {

    private final Map<Long, Author> authors = new ConcurrentHashMap<>();
    private final Map<Long, Book> books = new ConcurrentHashMap<>();

    public BookExtendedController() {
        authors.put(1L, new Author(1L, "Joshua Bloch"));
        authors.put(2L, new Author(2L, "Robert C. Martin"));

        books.put(1L, new Book(1L, 1L, "Effective Java", "Joshua Bloch", 2018));
        books.put(2L, new Book(2L, 1L, "Java Puzzlers", "Joshua Bloch", 2005));
        books.put(3L, new Book(3L, 2L, "Clean Code", "Robert C. Martin", 2008));
    }

    @GetMapping(value = "/books/{id}", produces = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE})
    public Book getBookById(@PathVariable Long id) {
        Book book = books.get(id);
        if (book == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Book not found: " + id);
        }
        return book;
    }

    @PatchMapping(value = "/books/{id}", produces = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE})
    public Book patchBook(@PathVariable Long id, @Valid @RequestBody BookPatchRequest request) {
        Book existing = books.get(id);
        if (existing == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Book not found: " + id);
        }
        String updatedTitle = (request.title() != null && !request.title().isBlank())
                ? request.title().trim() : existing.title();
        int updatedYear = (request.publishedYear() != null)
                ? request.publishedYear() : existing.publishedYear();

        Book updated = new Book(existing.id(), existing.authorId(), updatedTitle, existing.authorName(), updatedYear);
        books.put(id, updated);
        return updated;
    }

    @GetMapping(value = "/authors/{id}/books", produces = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE})
    public List<Book> getBooksByAuthor(@PathVariable Long id) {
        if (!authors.containsKey(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Author not found: " + id);
        }
        return books.values().stream()
                .filter(b -> b.authorId().equals(id))
                .toList();
    }
}
