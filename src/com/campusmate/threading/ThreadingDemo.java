package com.campusmate.threading;

import java.util.ArrayList;
import java.util.List;

/**
 * Experiment 6: Multithreading & Synchronization Demonstration Driver
 * 
 * Part A: Even & Odd Numbers concurrent execution (Thread Interleaving)
 * Part B: Train Ticket Reservation (Synchronized seat booking with 5 tickets and 10 threads)
 */
public class ThreadingDemo {

    public static void main(String[] args) {
        System.out.println("======================================================================");
        System.out.println("   ⚡ EXPERIMENT 6: MULTITHREADING & SYNCHRONIZATION DEMO            ");
        System.out.println("======================================================================\n");

        // 1. Run Part A: Even & Odd Concurrent Tasks
        demonstrateEvenOddThreads();

        // 2. Run Part B: Train Ticket Reservation (5 tickets, 10 passengers)
        demonstrateTrainReservation();
    }

    /**
     * PART A: Concurrent Even & Odd number printing.
     * Demonstrates that thread execution order is NOT guaranteed and outputs interleave.
     */
    public static void demonstrateEvenOddThreads() {
        System.out.println("######################################################################");
        System.out.println("  PART A: CONCURRENT EVEN AND ODD NUMBER GENERATION");
        System.out.println("  Notice: Output lines may interleave because both threads run concurrently.");
        System.out.println("          Thread scheduling order is managed by the OS and is NOT guaranteed.");
        System.out.println("######################################################################\n");

        int maxLimit = 10;
        int delayMs = 150; // Small delay to visualize interleaving

        // Create two tasks implementing Runnable
        Runnable evenTask = new EvenNumberTask(maxLimit, delayMs);
        Runnable oddTask = new OddNumberTask(maxLimit, delayMs);

        // Instantiate Thread objects
        Thread threadEven = new Thread(evenTask, "Thread-Even");
        Thread threadOdd = new Thread(oddTask, "Thread-Odd");

        // Launch concurrent execution
        threadEven.start();
        threadOdd.start();

        // Wait for both threads to finish before continuing
        try {
            threadEven.join();
            threadOdd.join();
        } catch (InterruptedException e) {
            System.err.println("Thread interrupted during join: " + e.getMessage());
            Thread.currentThread().interrupt();
        }

        System.out.println("✔ Part A Completed: Both Even and Odd threads finished execution.\n");
    }

    /**
     * PART B: Train Ticket Reservation Synchronization.
     * Starts with 5 tickets and launches 10 concurrent passenger threads.
     * Guarantees exactly 5 bookings succeed, 5 fail, and seats never drop below 0.
     */
    public static void demonstrateTrainReservation() {
        System.out.println("######################################################################");
        System.out.println("  PART B: TRAIN TICKET RESERVATION SYNCHRONIZATION");
        System.out.println("  Setup: 5 Available Tickets | 10 Concurrent Passenger Threads");
        System.out.println("  Objective: Verify mutual exclusion (synchronized), prevent overbooking,");
        System.out.println("             and ensure available tickets never drop below 0.");
        System.out.println("######################################################################\n");

        String trainName = "Campus Superfast (Express-1205)";
        int totalTickets = 5;

        // Shared TrainReservation resource
        TrainReservation reservation = new TrainReservation(trainName, totalTickets);

        // 10 passenger names
        String[] passengerNames = {
            "Aarav Patel",
            "Sneha Reddy",
            "Rohan Deshmukh",
            "Ananya Iyer",
            "Kunal Patil",
            "Pooja Hegde",
            "Varun Kulkarni",
            "Kavya Nair",
            "Aditya Verma",
            "Neha Joshi"
        };

        List<Thread> passengerThreads = new ArrayList<>();

        System.out.printf(">>> Starting booking for %s with %d seats available...%n%n", trainName, totalTickets);

        // Create and start 10 concurrent passenger threads
        for (int i = 0; i < passengerNames.length; i++) {
            String name = passengerNames[i];
            Runnable bookingTask = new PassengerBookingTask(reservation, name);
            Thread t = new Thread(bookingTask, "PassengerThread-" + (i + 1));
            passengerThreads.add(t);
        }

        // Launch all threads simultaneously
        for (Thread t : passengerThreads) {
            t.start();
        }

        // Wait for all passenger threads to finish booking attempts
        for (Thread t : passengerThreads) {
            try {
                t.join();
            } catch (InterruptedException e) {
                System.err.println("Thread join interrupted: " + e.getMessage());
                Thread.currentThread().interrupt();
            }
        }

        System.out.println();
        // Print final inventory report
        reservation.displaySummary();

        // Verification assertions
        if (reservation.getSuccessfulBookingsCount() == 5 &&
            reservation.getFailedBookingsCount() == 5 &&
            reservation.getAvailableTickets() == 0) {
            System.out.println("🎉 VERIFICATION RESULT: EXACTLY 5 bookings succeeded and 5 failed.");
            System.out.println("   No overbooking occurred. The synchronized method fully protected shared data!");
        } else {
            System.err.println("❌ Verification Failed: Synchronization breach detected!");
        }
        System.out.println();
    }
}
