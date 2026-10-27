package com.campusmate.device;

/**
 * Experiment 5: Multiple Interface Implementation (SmartAC)
 * 
 * SmartAC models a campus computer lab climate controller that implements both:
 * - ControllableDevice (power & status)
 * - InternetEnabled (centralized scheduling & Wi-Fi automation)
 */
public class SmartAC implements ControllableDevice, InternetEnabled {
    private String location;
    private boolean isPoweredOn;
    private boolean isWifiConnected;
    private int temperatureCelsius;
    private String mode;

    public SmartAC() {
        this("Computer Lab 1");
    }

    public SmartAC(String location) {
        this.location = location;
        this.isPoweredOn = false;
        this.isWifiConnected = false;
        this.temperatureCelsius = 22;
        this.mode = "Cool";
    }

    // --- Implementation of ControllableDevice ---

    @Override
    public void powerOn() {
        this.isPoweredOn = true;
        System.out.printf("❄️ [%s Smart AC] Power: ON. Air cooling started at %d °C.%n", location, temperatureCelsius);
    }

    @Override
    public void powerOff() {
        this.isPoweredOn = false;
        System.out.printf("❄️ [%s Smart AC] Power: OFF. Compressor shut down.%n", location);
    }

    @Override
    public void statusReport() {
        System.out.println("----------------------------------------");
        System.out.println("Device Type : Smart Air Conditioner ❄️");
        System.out.println("Location    : " + location);
        System.out.println("Power State : " + (isPoweredOn ? "ON (Cooling)" : "OFF (Standby)"));
        System.out.println("Wi-Fi Status: " + (isWifiConnected ? "Connected (HVAC Control)" : "Disconnected"));
        System.out.println("Temperature : " + temperatureCelsius + " °C");
        System.out.println("Mode        : " + mode);
        System.out.println("----------------------------------------");
    }

    // --- Implementation of InternetEnabled ---

    @Override
    public void connectWiFi() {
        if (!isPoweredOn) {
            System.out.printf("⚠️ Cannot connect Smart AC to Wi-Fi: Device is powered off.%n");
            return;
        }
        this.isWifiConnected = true;
        System.out.printf("📶 [%s Smart AC] Connected to Wi-Fi. Central thermostat linked. IP: 192.168.1.103%n", location);
    }

    // --- Device-specific Methods ---

    public void setTemperature(int targetTemp) {
        if (!isPoweredOn) {
            System.out.println("Cannot adjust temperature: AC is powered off.");
            return;
        }
        if (targetTemp >= 16 && targetTemp <= 30) {
            this.temperatureCelsius = targetTemp;
            System.out.printf("❄️ [%s Smart AC] Thermostat set to: %d °C%n", location, targetTemp);
        } else {
            System.out.printf("Invalid temperature: %d °C (Allowed range: 16°C to 30°C)%n", targetTemp);
        }
    }

    public void setMode(String newMode) {
        this.mode = newMode;
        System.out.printf("❄️ [%s Smart AC] Operating mode switched to: %s%n", location, newMode);
    }

    public boolean isPoweredOn() {
        return isPoweredOn;
    }

    public int getTemperatureCelsius() {
        return temperatureCelsius;
    }
}
