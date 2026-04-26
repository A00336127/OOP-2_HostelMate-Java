package com.hostelmate.model;

import java.time.LocalDate;

public record Allocation(
        int allocationId,
        int studentId,
        int roomId,
        LocalDate allocationDate,
        String status
) {
}
