package com.campusmate.threading;

/**
 * PassengerBookingTask represents an individual passenger requesting 1 ticket
 * on a concurrent thread.
 */
public class PassengerBookingTask implements Runnable {
    private final TrainReservation reservationSystem;
    private final String passengerName;

    /**
     * @param reservationSystem Shared ticket counter monitor
     * @param passengerName     Name of the booking passenger
     */
    public PassengerBookingTask(TrainReservation reservationSystem, String passengerName) {
        this.reservationSystem = reservationSystem;
        this.passengerName = passengerName;
    }

    @Override
    public void run() {
        // Attempt booking 1 ticket on the shared synchronized reservation instance
        reservationSystem.bookTicket(passengerName);
    }
}
