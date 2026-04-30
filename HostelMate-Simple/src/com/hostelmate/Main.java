package com.hostelmate;

import com.hostelmate.demo.Java25FeatureDemo;
import com.hostelmate.model.Admin;
import com.hostelmate.model.Room;
import com.hostelmate.model.StudentUser;
import com.hostelmate.model.User;
import com.hostelmate.service.AllocationService;
import com.hostelmate.service.ConcurrencyService;
import com.hostelmate.service.FileService;
import com.hostelmate.service.MessageService;
import com.hostelmate.service.RoomService;
import com.hostelmate.util.DateTimeUtil;

import java.time.LocalDate;
import java.time.Period;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Main {
    private final Scanner scanner = new Scanner(System.in);
    private final RoomService roomService = new RoomService();
    private final AllocationService allocationService = new AllocationService(roomService);
    private final ConcurrencyService concurrencyService = new ConcurrencyService(allocationService);
    private final FileService fileService = new FileService();
    private final MessageService messageService = new MessageService();
    private final Java25FeatureDemo java25FeatureDemo = new Java25FeatureDemo();

    private final List<RoomRequest> pendingRequests = new ArrayList<>();

    private record RoomRequest(int studentId, int roomId) {
    }

    public static void main(String[] args) {
        new Main().start();
    }

    private void start() {
        boolean running = true;

        while (running) {
            printRoleMenu();
            int roleChoice = readInt("Choice: ");

            switch (roleChoice) {
                case 1 -> {
                    User student = new StudentUser(2, "Rahul Student", "student@hostelmate.ie");
                    showDashboard(student);
                    studentMenu();
                }
                case 2 -> {
                    User admin = new Admin(1, "Hostel Admin", "admin@hostelmate.ie");
                    showDashboard(admin);
                    wardenMenu();
                }
                case 0 -> {
                    System.out.println("Thank you for using HostelMate.");
                    running = false;
                }
                default -> System.out.println("Invalid choice. Try again.");
            }
        }
    }

    private void printRoleMenu() {
        System.out.println("\nHostelMate Role Menu");
        System.out.println("1. Student");
        System.out.println("2. Warden");
        System.out.println("0. Exit");
    }

    private void studentMenu() {
        boolean back = false;

        while (!back) {
            printStudentMenu();
            int choice = readInt("Choice: ");

            switch (choice) {
                case 1 -> viewAvailableRooms();
                case 2 -> submitRoomRequest();
                case 0 -> back = true;
                default -> System.out.println("Invalid choice. Try again.");
            }
        }
    }

    private void printStudentMenu() {
        System.out.println("\nStudent Menu");
        System.out.println("1. View available rooms");
        System.out.println("2. Request room allocation");
        System.out.println("0. Back");
    }

    private void wardenMenu() {
        boolean back = false;

        while (!back) {
            printWardenMenu();
            int choice = readInt("Choice: ");

            switch (choice) {
                case 1 -> viewAllRooms();
                case 2 -> viewAvailableRooms();
                case 3 -> addRoom();
                case 4 -> sortRoomsByRent();
                case 5 -> sortRoomsByFloor();
                case 6 -> filterRoomsByType();
                case 7 -> approveRoomRequests();
                case 8 -> cancelAllocation();
                case 9 -> viewAllocations();
                case 10 -> javaFeatureMenu();
//                case 11 -> saveDataUsingNio2();
//                case 12 -> readSavedFiles();
//                case 13 -> changeLanguage();
//                case 14 -> concurrencyService.runConcurrentAllocationDemo();
//                case 15 -> java25FeatureDemo.run(roomService, allocationService);
//                case 16 -> showDateTimeDemo();
//                case 17 -> showStudentDashboardDemo();
                case 0 -> back = true;
                default -> System.out.println("Invalid choice. Try again.");
            }
        }
    }

    private void printWardenMenu() {
        System.out.println("\n" + messageService.get("menu.title") + "");
        System.out.println("1. View all rooms");
        System.out.println("2. View available rooms");
        System.out.println("3. Add room");
        System.out.println("4. Sort rooms by rent");
        System.out.println("5. Sort rooms by floor");
        System.out.println("6. Filter rooms by type");
        System.out.println("7. View and approve room requests");
        System.out.println("8. Cancel allocation");
        System.out.println("9. View allocations");
        System.out.println("10.  Java feature demonstrations");
//        System.out.println("11. Save data using NIO2");
//        System.out.println("12. Read saved files using NIO2");
//        System.out.println("13. Change language");
//        System.out.println("14. Run concurrency demo");
//        System.out.println("15. Run Java 25 demos");
//        System.out.println("16. Run Date/Time API demo");
//        System.out.println("17. Run pattern matching user demo");
        System.out.println("0. Back");
    }

    private void javaFeatureMenu() {
        boolean back = false;

        while (!back) {
            printJavaFeatureMenu();
            int choice = readInt("Choice: ");

            switch (choice) {
                case 1 -> showReports();
                case 2 -> saveDataUsingNio2();
                case 3 -> readSavedFiles();
                case 4 -> changeLanguage();
                case 5 -> concurrencyService.runConcurrentAllocationDemo();
                case 6 -> java25FeatureDemo.run(roomService, allocationService);
                case 7 -> showDateTimeDemo();
                case 8 -> showStudentDashboardDemo();
                case 0 -> back = true;
                default -> System.out.println("Invalid choice. Try again.");
            }
        }
    }

    private void printJavaFeatureMenu() {
        System.out.println("\nJava Feature Demonstrations");
        System.out.println("1. View stream reports");
        System.out.println("2. Save data using NIO2");
        System.out.println("3. Read saved files using NIO2");
        System.out.println("4. Change language");
        System.out.println("5. Run concurrency demo");
        System.out.println("6. Run Java 25 demos");
        System.out.println("7. Run Date/Time API demo");
        System.out.println("8. Run pattern matching user demo");
        System.out.println("0. Back");
    }


    private void submitRoomRequest() {
        int studentId = readInt("Student ID: ");
        int roomId = readInt("Room ID: ");

        pendingRequests.add(new RoomRequest(studentId, roomId));

        System.out.println("Room request submitted successfully.");
        System.out.println("Student " + studentId + " requested room " + roomId + ".");
        System.out.println("Status: Waiting for warden approval.");
    }

    private void approveRoomRequests() {
        if (pendingRequests.isEmpty()) {
            System.out.println("No pending room requests.");
            return;
        }

        System.out.println("\n Pending Room Requests");

        for (int i = 0; i < pendingRequests.size(); i++) {
            RoomRequest request = pendingRequests.get(i);
            System.out.println((i + 1) + ". Student ID: " + request.studentId()
                    + ", Requested Room ID: " + request.roomId());
        }

        int requestNumber = readInt("Enter request number to approve, or 0 to go back: ");

        if (requestNumber == 0) {
            return;
        }

        if (requestNumber < 1 || requestNumber > pendingRequests.size()) {
            System.out.println("Invalid request number.");
            return;
        }

        RoomRequest selectedRequest = pendingRequests.get(requestNumber - 1);

        String result = allocationService.allocateRoom(
                selectedRequest.studentId(),
                selectedRequest.roomId()
        );

        System.out.println(result);

        if (result.toLowerCase().contains("successful")) {
            pendingRequests.remove(requestNumber - 1);
            System.out.println("Request approved by warden.");
        } else {
            System.out.println("Request could not be approved.");
        }
    }

    private void viewAllRooms() {
        roomService.printRooms(roomService.getAllRooms());
    }

    private void viewAvailableRooms() {
        System.out.println(messageService.get("room.available"));
        roomService.printRooms(roomService.getAvailableRooms());
    }

    private void addRoom() {
        int id = readInt("Room ID: ");
        String number = readLine("Room number: ");
        int floor = readInt("Floor: ");
        String type = readLine("Room type: ");
        int capacity = readInt("Capacity: ");
        int occupied = readInt("Occupied seats: ");
        double rent = readDouble("Monthly rent: ");

        Room room = new Room(id, number, floor, type, capacity, occupied, rent);
        roomService.addRoom(room);
        System.out.println("Room added successfully.");
    }

    private void sortRoomsByRent() {
        roomService.printRooms(roomService.sortByRent());
    }

    private void sortRoomsByFloor() {
        roomService.printRooms(roomService.sortByFloor());
    }

    private void filterRoomsByType() {
        String type = readLine("Enter room type, for example Single, Premium, Budget: ");
        roomService.printRooms(roomService.filterByType(type));
    }

    private void cancelAllocation() {
        int studentId = readInt("Student ID: ");
        System.out.println(allocationService.cancelAllocation(studentId));
    }

    private void viewAllocations() {
        allocationService.printAllocations();
    }

    private void showReports() {
        System.out.println("\nStream Terminal Operation Reports");
        System.out.println("Total rooms using count(): " + roomService.countRooms());
        System.out.println("Cheapest room using min(): " + roomService.getCheapestRoom().orElse(null));
        System.out.println("Most expensive room using max(): " + roomService.getMostExpensiveRoom().orElse(null));
        System.out.println("Any premium room using findAny(): " + roomService.findAnyPremiumRoom().orElse(null));
        System.out.println("First room using findFirst(): " + roomService.getAllRooms().stream().findFirst().orElse(null));
        System.out.println("All rooms have valid capacity using allMatch(): " + roomService.allRoomsHaveValidCapacity());
        System.out.println("Any room available using anyMatch(): " + roomService.anyRoomAvailable());
        System.out.println("No invalid rent using noneMatch(): " + roomService.noInvalidRent());

        System.out.println("\n--- Intermediate Operations: filter, distinct, limit, map, sorted ---");
        roomService.getSortedRoomNumbers().forEach(System.out::println);

        System.out.println("\n--- Collectors.toMap() ---");
        roomService.roomsAsMap().forEach((id, room) -> System.out.println(id + " -> " + room.roomNumber()));

        System.out.println("\n--- Collectors.groupingBy(Room::floor) ---");
        Map<Integer, List<Room>> grouped = roomService.roomsGroupedByFloor();
        grouped.forEach((floor, rooms) -> System.out.println("Floor " + floor + ": " + rooms.size() + " room(s)"));

        System.out.println("\n--- Collectors.partitioningBy(Room::isAvailable) ---");
        Map<Boolean, List<Room>> partitioned = roomService.roomsPartitionedByAvailability();
        System.out.println("Available rooms: " + partitioned.get(true).size());
        System.out.println("Full rooms: " + partitioned.get(false).size());
    }

    private void saveDataUsingNio2() {
        fileService.saveRooms(roomService.getAllRooms());
        fileService.saveAllocations(allocationService.getAllAllocations());
        System.out.println(messageService.get("room.saved"));
    }

    private void readSavedFiles() {
        System.out.println("\n--- rooms.txt ---");
        fileService.readFile("rooms.txt");
        System.out.println("\n--- allocations.txt ---");
        fileService.readFile("allocations.txt");
    }

    private void changeLanguage() {
        String language = readLine("Enter language code: en, fr, ta: ");
        messageService.setLanguage(language);
        System.out.println(messageService.get("language.changed"));
    }

    private void showDateTimeDemo() {
        LocalDate requestDate = DateTimeUtil.today();
        LocalDate allocationDate = requestDate.plusDays(2);
        Period waitingTime = DateTimeUtil.waitingPeriod(requestDate, allocationDate);

        System.out.println("Request date: " + requestDate);
        System.out.println("Allocation date: " + allocationDate);
        System.out.println("Waiting period: " + waitingTime.getDays() + " days");
        System.out.println("Current request time: " + DateTimeUtil.currentRequestTime());
        System.out.println("Current time in Ireland: " + DateTimeUtil.currentTimeInIreland());
    }

    private void showStudentDashboardDemo() {
        User user = new StudentUser(2, "Rahul Student", "student@hostelmate.ie");
        showDashboard(user);
    }

    private void showDashboard(User user) {
        String dashboard = switch (user) {
            case Admin admin -> "Welcome Admin: " + admin.name();
            case StudentUser student -> "Welcome Student: " + student.name();
        };
        System.out.println(dashboard);
    }

    private int readInt(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Enter a valid whole number.");
            }
        }
    }

    private double readDouble(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Double.parseDouble(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Enter a valid decimal number.");
            }
        }
    }

    private String readLine(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine();
    }
}