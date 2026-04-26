package com.hostelmate.demo;

import com.hostelmate.service.AllocationService;
import com.hostelmate.service.RoomService;
import com.hostelmate.util.SessionContext;

public class Java25FeatureDemo {
    public void run(RoomService roomService, AllocationService allocationService) {
        runScopedValueDemo(allocationService);
        runStreamGathererDemo(roomService);
        FlexibleConstructorDemo.runDemo();
    }

    private void runScopedValueDemo(AllocationService allocationService) {
        System.out.println("\nJava 25 Scoped Values demo");
        ScopedValue.where(SessionContext.CURRENT_USER_EMAIL, "student@tus.ie")
                .run(allocationService::showCurrentUserSession);
    }

    private void runStreamGathererDemo(RoomService roomService) {
        System.out.println("\nJava 25 Stream Gatherers demo: rooms in batches of 3");
        roomService.roomsInBatchesOfThree().forEach(batch -> {
            System.out.println("Room batch:");
            batch.forEach(room -> System.out.println(" - " + room.roomNumber() + " on floor " + room.floor()));
        });
    }
}
