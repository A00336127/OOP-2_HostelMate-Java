package com.hostelmate.model;

public record Room(
        int roomId,
        String roomNumber,
        int floor,
        String roomType,
        int capacity,
        int occupiedSeats,
        double monthlyRent
) {
    public Room {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be greater than zero");
        }
        if (occupiedSeats < 0 || occupiedSeats > capacity) {
            throw new IllegalArgumentException("Occupied seats must be between 0 and capacity");
        }
        if (monthlyRent <= 0) {
            throw new IllegalArgumentException("Monthly rent must be greater than zero");
        }
    }

    public boolean isAvailable() {
        return occupiedSeats < capacity;
    }

    public int availableSeats() {
        return capacity - occupiedSeats;
    }

    public Room withOneMoreOccupiedSeat() {
        if (!isAvailable()) {
            throw new IllegalStateException("Room is already full");
        }
        return new Room(roomId, roomNumber, floor, roomType, capacity, occupiedSeats + 1, monthlyRent);
    }

    public Room withOneLessOccupiedSeat() {
        if (occupiedSeats == 0) {
            return this;
        }
        return new Room(roomId, roomNumber, floor, roomType, capacity, occupiedSeats - 1, monthlyRent);
    }
}
