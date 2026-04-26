package com.hostelmate.service;

import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class ConcurrencyService {
    private final AllocationService allocationService;

    public ConcurrencyService(AllocationService allocationService) {
        this.allocationService = allocationService;
    }

    public void runConcurrentAllocationDemo() {
        System.out.println("Concurrency demo: two students try to book the same last room seat.");

        try (ExecutorService executor = Executors.newFixedThreadPool(2)) {
            List<Callable<String>> tasks = List.of(
                    () -> allocationService.allocateRoom(1001, 102),
                    () -> allocationService.allocateRoom(1002, 102)
            );

            List<Future<String>> results = executor.invokeAll(tasks);
            for (Future<String> result : results) {
                System.out.println(result.get());
            }
        } catch (Exception e) {
            System.out.println("Concurrency demo failed: " + e.getMessage());
        }
    }
}
