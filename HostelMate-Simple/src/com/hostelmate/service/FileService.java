package com.hostelmate.service;

import com.hostelmate.model.Allocation;
import com.hostelmate.model.Room;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.List;

public class FileService {
    private final Path dataDirectory = Path.of("data");

    public void saveRooms(List<Room> rooms) {
        Path file = dataDirectory.resolve("rooms.txt");
        try {
            Files.createDirectories(dataDirectory);
            StringBuilder builder = new StringBuilder();
            for (Room room : rooms) {
                builder.append(room).append(System.lineSeparator());
            }
            Files.writeString(file, builder.toString(), StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
            System.out.println("Rooms saved to: " + file.toAbsolutePath());
        } catch (IOException e) {
            System.out.println("Could not save rooms: " + e.getMessage());
        }
    }

    public void saveAllocations(List<Allocation> allocations) {
        Path file = dataDirectory.resolve("allocations.txt");
        try {
            Files.createDirectories(dataDirectory);
            StringBuilder builder = new StringBuilder();
            for (Allocation allocation : allocations) {
                builder.append(allocation).append(System.lineSeparator());
            }
            Files.writeString(file, builder.toString(), StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
            System.out.println("Allocations saved to: " + file.toAbsolutePath());
        } catch (IOException e) {
            System.out.println("Could not save allocations: " + e.getMessage());
        }
    }

    public void readFile(String fileName) {
        Path file = dataDirectory.resolve(fileName);
        try {
            if (Files.notExists(file)) {
                System.out.println("File does not exist yet: " + file.toAbsolutePath());
                return;
            }
            System.out.println(Files.readString(file));
        } catch (IOException e) {
            System.out.println("Could not read file: " + e.getMessage());
        }
    }
}
