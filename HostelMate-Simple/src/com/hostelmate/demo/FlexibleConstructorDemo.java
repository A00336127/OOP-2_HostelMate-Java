package com.hostelmate.demo;

class BaseHostelRoom {
    BaseHostelRoom(String roomNumber, int capacity) {
        System.out.println("BaseHostelRoom created: " + roomNumber + " with capacity " + capacity);
    }
}

public class FlexibleConstructorDemo extends BaseHostelRoom {
    public FlexibleConstructorDemo(String roomNumber, int capacity) {
        if (roomNumber == null || roomNumber.isBlank()) {
            throw new IllegalArgumentException("Room number cannot be blank");
        }
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be greater than zero");
        }

        super(roomNumber.trim(), capacity);
    }

    public static void runDemo() {
        System.out.println("Java 25 Flexible Constructor Bodies demo");
        new FlexibleConstructorDemo(" D-401 ", 2);
    }
}
