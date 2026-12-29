package com.books;

import org.springframework.boot.actuate.health.Health;
import org.springframework.boot.actuate.health.HealthIndicator;
import org.springframework.stereotype.Component;

@Component
public class BookStoreHealthIndicator implements HealthIndicator {

    private final BookController bookController;

    public BookStoreHealthIndicator(BookController bookController) {
        this.bookController = bookController;
    }

    @Override
    public Health health() {
        int count = bookController.getBookCount();
        return Health.up()
                .withDetail("bookCount", count)
                .withDetail("status", "Books store operational")
                .build();
    }
}
