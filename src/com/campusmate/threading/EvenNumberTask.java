package com.campusmate.threading;

/**
 * Experiment 6 - Part A: Multithreading (Even Number Task)
 * 
 * Implements Runnable to generate and print even numbers concurrently.
 * Demonstrates:
 * - The Runnable interface pattern
 * - Thread concurrency and non-deterministic scheduling
 * - Thread.sleep() for simulating processing delay
 */
public class EvenNumberTask implements Runnable {
    private final int maxLimit;
    private final int delayMs;

    /**
     * @param maxLimit Upper bound up to which numbers are printed
     * @param delayMs  Millisecond delay between consecutive prints
     */
    public EvenNumberTask(int maxLimit, int delayMs) {
        this.maxLimit = maxLimit;
        this.delayMs = delayMs;
    }

    @Override
    public void run() {
        String threadName = Thread.currentThread().getName();
        System.out.printf("🟢 [%s] Started: Printing EVEN numbers up to %d...%n", threadName, maxLimit);

        for (int i = 2; i <= maxLimit; i += 2) {
            System.out.printf("   [EVEN-THREAD] %s -> %d%n", threadName, i);
            try {
                // Yield execution to allow interleaving with the odd thread
                Thread.sleep(delayMs);
            } catch (InterruptedException e) {
                System.out.printf("⚠️ [%s] Interrupted.%n", threadName);
                Thread.currentThread().interrupt();
                break;
            }
        }

        System.out.printf("🏁 [%s] Finished all even numbers.%n", threadName);
    }
}
