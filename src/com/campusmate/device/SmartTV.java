package com.campusmate.device;

/**
 * Experiment 5: Multiple Interface Implementation (SmartTV)
 * 
 * SmartTV models a seminar hall display screen that implements both:
 * - ControllableDevice (power & status)
 * - InternetEnabled (Wi-Fi streaming)
 */
public class SmartTV implements ControllableDevice, InternetEnabled {
    private String location;
    private boolean isPoweredOn;
    private boolean isWifiConnected;
    private String currentInput;
    private int volume;

    public SmartTV() {
        this("Seminar Hall A");
    }

    public SmartTV(String location) {
        this.location = location;
        this.isPoweredOn = false;
        this.isWifiConnected = false;
        this.currentInput = "HDMI 1 (Presentation Laptop)";
        this.volume = 20;
    }

    // --- Implementation of ControllableDevice ---

    @Override
    public void powerOn() {
        this.isPoweredOn = true;
        System.out.printf("📺 [%s Smart TV] Power: ON. Display screen active.%n", location);
    }

    @Override
    public void powerOff() {
        this.isPoweredOn = false;
        System.out.printf("📺 [%s Smart TV] Power: OFF. Entering standby mode.%n", location);
    }

    @Override
    public void statusReport() {
        System.out.println("----------------------------------------");
        System.out.println("Device Type : Smart TV 📺");
        System.out.println("Location    : " + location);
        System.out.println("Power State : " + (isPoweredOn ? "ON (Active)" : "OFF (Standby)"));
        System.out.println("Wi-Fi Status: " + (isWifiConnected ? "Connected (Campus-Secure)" : "Disconnected"));
        System.out.println("Input Source: " + currentInput);
        System.out.println("Volume Level: " + volume + " / 100");
        System.out.println("----------------------------------------");
    }

    // --- Implementation of InternetEnabled ---

    @Override
    public void connectWiFi() {
        if (!isPoweredOn) {
            System.out.printf("⚠️ Cannot connect Smart TV to Wi-Fi: Device is powered off.%n");
            return;
        }
        this.isWifiConnected = true;
        System.out.printf("📶 [%s Smart TV] Connected to Wi-Fi successfully. IP: 192.168.1.101%n", location);
    }

    // --- Device-specific Methods ---

    public void switchInput(String newInput) {
        if (isPoweredOn) {
            this.currentInput = newInput;
            System.out.printf("📺 [%s Smart TV] Input source changed to: %s%n", location, newInput);
        } else {
            System.out.println("Cannot switch input: TV is powered off.");
        }
    }

    public boolean isPoweredOn() {
        return isPoweredOn;
    }

    public String getLocation() {
        return location;
    }
}
