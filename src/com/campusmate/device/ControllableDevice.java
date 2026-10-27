package com.campusmate.device;

/**
 * Experiment 5: Interfaces (Contract 1)
 * 
 * ControllableDevice specifies the essential control operations that
 * every campus smart appliance must implement.
 * 
 * Demonstrates:
 * - Pure abstraction: All methods are public and abstract by default
 * - Loose coupling: Callers interact via this interface without needing
 *   to know the specific appliance type (TV, Fridge, AC).
 */
public interface ControllableDevice {

    /**
     * Powers on the device.
     */
    void powerOn();

    /**
     * Powers off the device.
     */
    void powerOff();

    /**
     * Outputs or prints the operational status report of the device.
     */
    void statusReport();
}
