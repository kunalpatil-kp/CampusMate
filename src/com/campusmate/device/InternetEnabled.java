package com.campusmate.device;

/**
 * Experiment 5: Interfaces (Contract 2)
 * 
 * InternetEnabled specifies Wi-Fi and IoT connectivity behaviors.
 * 
 * Demonstrates:
 * - Interface-based multiple inheritance (a class can implement both
 *   ControllableDevice AND InternetEnabled, bypassing Java's single class inheritance restriction).
 */
public interface InternetEnabled {

    /**
     * Connects the device to default campus Wi-Fi network.
     */
    void connectWiFi();

    /**
     * Connects the device to a specified Wi-Fi SSID network.
     * 
     * @param ssid Network name
     */
    default void connectWiFi(String ssid) {
        System.out.println("Connecting to network: " + ssid + "...");
        connectWiFi();
    }
}
