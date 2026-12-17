package com.books;

import jakarta.validation.constraints.Min;

public record BookPatchRequest(
        String title,
        @Min(value = 1450, message = "Published year must be >= 1450") Integer publishedYear
) {}
