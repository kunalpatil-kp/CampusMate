package com.campusmate.threading;

/**
 * Experiment 6 - Part B: Synchronization & Race Condition Prevention
 * 
 * TrainReservation models a shared ticket booking counter accessed concurrently
 * by multiple passenger threads.
 * 
 * Demonstrates:
 * - Critical section protection using the 'synchronized' keyword
 * - Mutual exclusion (Mutex lock): Only one thread can execute bookTicket() at any instant
 * - Prevention of race conditions (e.g. check-then-act race leading to negative seats or double allocation)
 * - Atomic inventory decrement
 */
public class TrainReservation {
    private final String trainName;
    private final int totalTickets;
    private int availableTickets;
    private int successfulBookingsCount = 0;
    private int failedBookingsCount = 0;

    /**
     * @param trainName    Title of the railway service
     * @param totalTickets Starting seat/ticket quota
     */
    public TrainReservation(String trainName, int totalTickets) {
        this.trainName = trainName;
        this.totalTickets = Math.max(0, totalTickets);
        this.availableTickets = this.totalTickets;
    }

    /**
     * Synchronized method ensuring thread-safe ticket booking.
     * 
     * Why synchronized?
     * Without 'synchronized', two concurrent threads could both observe
     * 'availableTickets == 1' at the exact same instant, and both decrement it,
     * causing availableTickets to become 0 and then -1 (Overbooking bug!).
     * 
     * With 'synchronized', the calling thread acquires the intrinsic monitor lock
     * on 'this' TrainReservation instance. Other threads must wait in BLOCKED state.
     * 
     * @param passengerName Name of passenger requesting 1 ticket
     * @return true if booking succeeded, false if sold out
     */
    public synchronized boolean bookTicket(String passengerName) {
        String threadName = Thread.currentThread().getName();

        // Critical Section: Inspect & Update shared availableTickets
        if (availableTickets > 0) {
            // Allocate seat
            int allocatedSeatNumber = (totalTickets - availableTickets) + 1;
            availableTickets--; // Decrement inventory atomically under lock
            successfulBookingsCount++;

            System.out.printf("  ✔ [SUCCESS] %-14s booked 1 ticket on %s! Seat #S1-%02d | Remaining Seats: %d (Handled by: %s)%n",
                    passengerName, trainName, allocatedSeatNumber, availableTickets, threadName);
            return true;
        } else {
            // Sold out
            failedBookingsCount++;
            System.out.printf("  ❌ [FAILED]  %-14s could NOT book ticket. Train %s is SOLD OUT! (Handled by: %s)%n",
                    passengerName, trainName, threadName);
            return false;
        }
    }

    // --- Accessor Methods ---

    public synchronized int getAvailableTickets() {
        return availableTickets;
    }

    public int getTotalTickets() {
        return totalTickets;
    }

    public String getTrainName() {
        return trainName;
    }

    public synchronized int getSuccessfulBookingsCount() {
        return successfulBookingsCount;
    }

    public synchronized int getFailedBookingsCount() {
        return failedBookingsCount;
    }

    public synchronized void displaySummary() {
        System.out.println("----------------------------------------------------------------------");
        System.out.println("  TRAIN RESERVATION FINAL AUDIT REPORT");
        System.out.println("----------------------------------------------------------------------");
        System.out.println("Train Name         : " + trainName);
        System.out.println("Total Quota        : " + totalTickets);
        System.out.println("Confirmed Bookings : " + successfulBookingsCount);
        System.out.println("Rejected Requests  : " + failedBookingsCount);
        System.out.println("Available Seats    : " + availableTickets + " (Strictly >= 0)");
        System.out.println("Thread Safety Audit: " + (availableTickets >= 0 ? "PASSED (Zero Overbooking)" : "FAILED"));
        System.out.println("----------------------------------------------------------------------");
    }
}
