package com.books;

import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@RestController
@RequestMapping("/api/books")
public class BookController {

    private static final Logger log = LoggerFactory.getLogger(BookController.class);

    private final Map<Long, Book> store = new ConcurrentHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(0);

    @PostMapping
    public ResponseEntity<Book> create(@Valid @RequestBody BookRequest request,
                                       @RequestHeader(value = "X-User-Email", required = false) String userEmail) {
        long id = idGenerator.incrementAndGet();
        Book created = new Book(id, request.title().trim(), request.author().trim(),
                request.isbn().trim(), request.publishedYear());
        store.put(id, created);
        log.info("Created book id={} title={} requestedBy={}",
                id, created.title(), EmailMasker.mask(userEmail));
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(id)
                .toUri();
        return ResponseEntity.created(location).body(created);
    }

    public int getBookCount() {
        return store.size();
    }
}
