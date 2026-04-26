package com.hostelmate.service;

import com.hostelmate.model.Room;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.util.stream.Gatherers;

public class RoomService {
    private final List<Room> rooms = new ArrayList<>();

    public RoomService() {
        seedRooms();
    }

    private void seedRooms() {
        rooms.add(new Room(101, "A-101", 1, "Single", 1, 0, 650.00));
        rooms.add(new Room(102, "A-102", 1, "Double Sharing", 2, 1, 430.00));
        rooms.add(new Room(201, "B-201", 2, "Triple Sharing", 3, 3, 330.00));
        rooms.add(new Room(202, "B-202", 2, "Premium", 1, 0, 800.00));
        rooms.add(new Room(301, "C-301", 3, "Budget", 4, 2, 280.00));
        rooms.add(new Room(302, "C-302", 3, "Double Sharing", 2, 0, 450.00));
    }

    public synchronized void addRoom(Room room) {
        rooms.add(room);
    }

    public synchronized List<Room> getAllRooms() {
        return new ArrayList<>(rooms);
    }

    public synchronized Optional<Room> findRoomById(int roomId) {
        return rooms.stream()
                .filter(room -> room.roomId() == roomId)
                .findFirst();
    }

    public synchronized List<Room> getAvailableRooms() {
        Predicate<Room> availableRoom = Room::isAvailable;
        return rooms.stream()
                .filter(availableRoom)
                .toList();
    }

    public synchronized List<Room> sortByRent() {
        return rooms.stream()
                .sorted(Comparator.comparing(Room::monthlyRent))
                .toList();
    }

    public synchronized List<Room> sortByFloor() {
        return rooms.stream()
                .sorted(Comparator.comparing(Room::floor))
                .toList();
    }

    public synchronized List<Room> filterByType(String type) {
        return rooms.stream()
                .filter(room -> room.roomType().equalsIgnoreCase(type))
                .distinct()
                .limit(10)
                .sorted(Comparator.comparing(Room::monthlyRent))
                .toList();
    }

    public synchronized List<String> getSortedRoomNumbers() {
        return rooms.stream()
                .filter(Room::isAvailable)
                .map(Room::roomNumber)
                .sorted()
                .toList();
    }

    public synchronized Optional<Room> getCheapestRoom() {
        return rooms.stream()
                .min(Comparator.comparing(Room::monthlyRent));
    }

    public synchronized Optional<Room> getMostExpensiveRoom() {
        return rooms.stream()
                .max(Comparator.comparing(Room::monthlyRent));
    }

    public synchronized Optional<Room> findAnyPremiumRoom() {
        return rooms.stream()
                .filter(room -> room.roomType().equalsIgnoreCase("Premium"))
                .findAny();
    }

    public synchronized long countRooms() {
        return rooms.stream().count();
    }

    public synchronized boolean allRoomsHaveValidCapacity() {
        return rooms.stream().allMatch(room -> room.capacity() > 0);
    }

    public synchronized boolean anyRoomAvailable() {
        return rooms.stream().anyMatch(Room::isAvailable);
    }

    public synchronized boolean noInvalidRent() {
        return rooms.stream().noneMatch(room -> room.monthlyRent() <= 0);
    }

    public synchronized Map<Integer, Room> roomsAsMap() {
        return rooms.stream()
                .collect(Collectors.toMap(Room::roomId, Function.identity()));
    }

    public synchronized Map<Integer, List<Room>> roomsGroupedByFloor() {
        return rooms.stream()
                .collect(Collectors.groupingBy(Room::floor));
    }

    public synchronized Map<Boolean, List<Room>> roomsPartitionedByAvailability() {
        return rooms.stream()
                .collect(Collectors.partitioningBy(Room::isAvailable));
    }

    public synchronized List<List<Room>> roomsInBatchesOfThree() {
        return rooms.stream()
                .sorted(Comparator.comparing(Room::floor).thenComparing(Room::roomNumber))
                .gather(Gatherers.windowFixed(3))
                .toList();
    }

    public synchronized boolean occupySeat(int roomId) {
        for (int i = 0; i < rooms.size(); i++) {
            Room room = rooms.get(i);
            if (room.roomId() == roomId) {
                if (!room.isAvailable()) {
                    return false;
                }
                rooms.set(i, room.withOneMoreOccupiedSeat());
                return true;
            }
        }
        return false;
    }

    public synchronized boolean releaseSeat(int roomId) {
        for (int i = 0; i < rooms.size(); i++) {
            Room room = rooms.get(i);
            if (room.roomId() == roomId) {
                rooms.set(i, room.withOneLessOccupiedSeat());
                return true;
            }
        }
        return false;
    }

    public void printRooms(List<Room> roomList) {
        Consumer<Room> printRoom = room -> System.out.printf(
                "ID: %d | Room: %s | Floor: %d | Type: %s | Capacity: %d | Occupied: %d | Available: %d | Rent: €%.2f%n",
                room.roomId(), room.roomNumber(), room.floor(), room.roomType(), room.capacity(),
                room.occupiedSeats(), room.availableSeats(), room.monthlyRent()
        );
        roomList.forEach(printRoom);
    }
}
