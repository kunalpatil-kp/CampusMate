package com.campusmate.device;

/**
 * Experiment 5: Multiple Interface Implementation (SmartFridge)
 * 
 * SmartFridge models a campus cafeteria cooling unit that implements both:
 * - ControllableDevice (power & status)
 * - InternetEnabled (remote temperature tracking & Wi-Fi alerts)
 */
public class SmartFridge implements ControllableDevice, InternetEnabled {
    private String location;
    private boolean isPoweredOn;
    private boolean isWifiConnected;
    private int temperatureCelsius;

    public SmartFridge() {
        this("Campus Cafeteria");
    }

    public SmartFridge(String location) {
        this.location = location;
        this.isPoweredOn = true; // Fridges default to on
        this.isWifiConnected = false;
        this.temperatureCelsius = 4;
    }

    // --- Implementation of ControllableDevice ---

    @Override
    public void powerOn() {
        this.isPoweredOn = true;
        System.out.printf("🧊 [%s Smart Fridge] Compressor: ON. Cooling initiated.%n", location);
    }

    @Override
    public void powerOff() {
        this.isPoweredOn = false;
        System.out.printf("🧊 [%s Smart Fridge] Compressor: OFF. Warning: Temperature will rise.%n", location);
    }

    @Override
    public void statusReport() {
        System.out.println("----------------------------------------");
        System.out.println("Device Type : Smart Fridge 🧊");
        System.out.println("Location    : " + location);
        System.out.println("Power State : " + (isPoweredOn ? "ON (Cooling)" : "OFF (Defrost)"));
        System.out.println("Wi-Fi Status: " + (isWifiConnected ? "Connected (IoT Monitor)" : "Disconnected"));
        System.out.println("Target Temp : " + temperatureCelsius + " °C");
        System.out.println("----------------------------------------");
    }

    // --- Implementation of InternetEnabled ---

    @Override
    public void connectWiFi() {
        if (!isPoweredOn) {
            System.out.printf("⚠️ Cannot connect Smart Fridge to Wi-Fi: Device is powered off.%n");
            return;
        }
        this.isWifiConnected = true;
        System.out.printf("📶 [%s Smart Fridge] Connected to Wi-Fi. Telemetry sync active. IP: 192.168.1.102%n", location);
    }

    // --- Device-specific Methods ---

    public void adjustTemperature(int newTemp) {
        if (!isPoweredOn) {
            System.out.println("Cannot adjust temperature: Fridge is powered off.");
            return;
        }
        if (newTemp >= 1 && newTemp <= 10) {
            this.temperatureCelsius = newTemp;
            System.out.printf("🧊 [%s Smart Fridge] Temperature adjusted to: %d °C%n", location, newTemp);
        } else {
            System.out.printf("Invalid temperature: %d °C (Safe range: 1°C to 10°C)%n", newTemp);
        }
    }

    public boolean isPoweredOn() {
        return isPoweredOn;
    }

    public int getTemperatureCelsius() {
        return temperatureCelsius;
    }
}
