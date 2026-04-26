package com.hostelmate.service;

import com.hostelmate.model.Allocation;
import com.hostelmate.util.DateTimeUtil;
import com.hostelmate.util.SessionContext;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Supplier;

public class AllocationService {
    private final RoomService roomService;
    private final List<Allocation> allocations = new ArrayList<>();
    private final AtomicInteger allocationSequence = new AtomicInteger(1);

    public AllocationService(RoomService roomService) {
        this.roomService = roomService;
    }

    public synchronized String allocateRoom(int studentId, int roomId) {
        boolean alreadyAllocated = allocations.stream()
                .anyMatch(allocation -> allocation.studentId() == studentId
                        && allocation.status().equalsIgnoreCase("ACTIVE"));

        if (alreadyAllocated) {
            return "Student " + studentId + " already has an active allocation.";
        }

        boolean seatBooked = roomService.occupySeat(roomId);
        if (!seatBooked) {
            return "Allocation failed for student " + studentId + ". Room is full or not found.";
        }

        Supplier<LocalDate> today = DateTimeUtil::today;
        Allocation allocation = new Allocation(
                allocationSequence.getAndIncrement(),
                studentId,
                roomId,
                today.get(),
                "ACTIVE"
        );
        allocations.add(allocation);
        return "Allocation successful: Student " + studentId + " allocated to room " + roomId;
    }

    public synchronized String cancelAllocation(int studentId) {
        Optional<Allocation> activeAllocation = allocations.stream()
                .filter(allocation -> allocation.studentId() == studentId)
                .filter(allocation -> allocation.status().equalsIgnoreCase("ACTIVE"))
                .findFirst();

        if (activeAllocation.isEmpty()) {
            return "No active allocation found for student " + studentId;
        }

        Allocation old = activeAllocation.get();
        allocations.remove(old);
        allocations.add(new Allocation(old.allocationId(), old.studentId(), old.roomId(), old.allocationDate(), "CANCELLED"));
        roomService.releaseSeat(old.roomId());
        return "Allocation cancelled for student " + studentId;
    }

    public synchronized List<Allocation> getAllAllocations() {
        return new ArrayList<>(allocations);
    }

    public void showCurrentUserSession() {
        if (SessionContext.CURRENT_USER_EMAIL.isBound()) {
            System.out.println("Current logged-in user from ScopedValue: " + SessionContext.CURRENT_USER_EMAIL.get());
        } else {
            System.out.println("No current user session found.");
        }
    }

    public void printAllocations() {
        if (allocations.isEmpty()) {
            System.out.println("No allocations found.");
            return;
        }
        allocations.forEach(allocation -> System.out.printf(
                "Allocation ID: %d | Student ID: %d | Room ID: %d | Date: %s | Status: %s%n",
                allocation.allocationId(), allocation.studentId(), allocation.roomId(),
                allocation.allocationDate(), allocation.status()
        ));
    }
}
