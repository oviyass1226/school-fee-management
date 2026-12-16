package com.books;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@RestController
@RequestMapping("/api/books")
public class BookController {

    private final Map<Long, Book> store = new ConcurrentHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(0);

    public BookController() {
        createInternal(new BookRequest("Effective Java", "Joshua Bloch", 2018));
        createInternal(new BookRequest("Clean Code", "Robert C. Martin", 2008));
    }

    @GetMapping
    public List<Book> getBooks(
            @RequestParam(required = false) String title,
            @RequestParam(required = false) String author) {
        return store.values().stream()
                .filter(b -> title == null || title.isBlank()
                        || b.title().toLowerCase().contains(title.trim().toLowerCase()))
                .filter(b -> author == null || author.isBlank()
                        || b.author().toLowerCase().contains(author.trim().toLowerCase()))
                .toList();
    }

    @GetMapping("/{id}")
    public Book getBookById(@PathVariable Long id) {
        Book book = store.get(id);
        if (book == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Book not found: " + id);
        }
        return book;
    }

    @PostMapping
    public ResponseEntity<Book> createBook(@Valid @RequestBody BookRequest request) {
        Book created = createInternal(request);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(created.id())
                .toUri();
        return ResponseEntity.created(location).body(created);
    }

    @PutMapping("/{id}")
    public Book updateBook(@PathVariable Long id, @Valid @RequestBody BookRequest request) {
        if (!store.containsKey(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Book not found: " + id);
        }
        Book updated = new Book(id, request.title().trim(), request.author().trim(), request.publishedYear());
        store.put(id, updated);
        return updated;
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBook(@PathVariable Long id) {
        if (store.remove(id) == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Book not found: " + id);
        }
        return ResponseEntity.noContent().build();
    }

    private Book createInternal(BookRequest request) {
        long id = idGenerator.incrementAndGet();
        Book book = new Book(id, request.title().trim(), request.author().trim(), request.publishedYear());
        store.put(id, book);
        return book;
    }
}
