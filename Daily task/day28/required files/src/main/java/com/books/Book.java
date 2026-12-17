package com.books;

public record Book(Long id, Long authorId, String title, String authorName, int publishedYear) {}
