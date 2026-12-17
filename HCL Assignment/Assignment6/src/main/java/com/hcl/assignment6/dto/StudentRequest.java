package com.hcl.assignment6.dto;

import jakarta.validation.constraints.*;

public record StudentRequest(
        @NotBlank(message = "Roll number is required") String rollNumber,
        @NotBlank(message = "Name is required") String name,
        @NotBlank(message = "Email is required") @Email(message = "Invalid email format") String email,
        @NotBlank(message = "Department is required") String department,
        @NotNull(message = "GPA is required")
        @DecimalMin(value = "0.0", message = "GPA must be >= 0.0")
        @DecimalMax(value = "10.0", message = "GPA must be <= 10.0") Double gpa
) {}
