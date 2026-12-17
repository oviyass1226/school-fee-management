package com.hcl.assignment6.dto;

public record StudentResponse(
        Long id,
        String rollNumber,
        String name,
        String email,
        String department,
        Double gpa
) {}
