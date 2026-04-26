package com.hostelmate.model;

public record Student(
        int studentId,
        String name,
        String course,
        int year,
        String email
) {
}
