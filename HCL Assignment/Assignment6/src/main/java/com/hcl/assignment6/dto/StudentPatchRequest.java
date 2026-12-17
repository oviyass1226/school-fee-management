package com.hcl.assignment6.dto;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Email;

public record StudentPatchRequest(
        String name,
        @Email(message = "Invalid email format") String email,
        String department,
        @DecimalMin(value = "0.0", message = "GPA must be >= 0.0")
        @DecimalMax(value = "10.0", message = "GPA must be <= 10.0") Double gpa
) {}
