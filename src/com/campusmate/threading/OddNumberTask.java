package com.campusmate.threading;

/**
 * Experiment 6 - Part A: Multithreading (Odd Number Task)
 * 
 * Implements Runnable to generate and print odd numbers concurrently.
 * Demonstrates:
 * - Independent thread execution path
 * - Non-deterministic output interleaving with EvenNumberTask
 * - Cooperative execution via Thread.sleep()
 */
public class OddNumberTask implements Runnable {
    private final int maxLimit;
    private final int delayMs;

    /**
     * @param maxLimit Upper bound up to which numbers are printed
     * @param delayMs  Millisecond delay between consecutive prints
     */
    public OddNumberTask(int maxLimit, int delayMs) {
        this.maxLimit = maxLimit;
        this.delayMs = delayMs;
    }

    @Override
    public void run() {
        String threadName = Thread.currentThread().getName();
        System.out.printf("🟣 [%s] Started: Printing ODD numbers up to %d...%n", threadName, maxLimit);

        for (int i = 1; i <= maxLimit; i += 2) {
            System.out.printf("   [ODD-THREAD]  %s -> %d%n", threadName, i);
            try {
                // Yield execution to allow interleaving with the even thread
                Thread.sleep(delayMs);
            } catch (InterruptedException e) {
                System.out.printf("⚠️ [%s] Interrupted.%n", threadName);
                Thread.currentThread().interrupt();
                break;
            }
        }

        System.out.printf("🏁 [%s] Finished all odd numbers.%n", threadName);
    }
}
