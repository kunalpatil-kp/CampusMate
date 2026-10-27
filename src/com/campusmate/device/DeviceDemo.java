package com.campusmate.device;

import java.util.Scanner;

/**
 * Experiment 5: Interfaces Demonstration & Interactive Controller
 * 
 * Demonstrates:
 * 1. Interface references pointing to implementing class objects:
 *      ControllableDevice device = new SmartTV();
 * 2. Polymorphic method invocation:
 *      device.powerOn();
 *      device.statusReport();
 * 3. Multiple interface implementation and type casting:
 *      InternetEnabled iot = (InternetEnabled) device;
 *      iot.connectWiFi();
 */
public class DeviceDemo {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        SmartTV tv = new SmartTV("Seminar Hall 1");
        SmartFridge fridge = new SmartFridge("Campus Cafeteria");
        SmartAC ac = new SmartAC("Computer Lab 2");

        // Array of interface references demonstrating polymorphic iteration
        ControllableDevice[] devices = { tv, fridge, ac };

        System.out.println("======================================================================");
        System.out.println("   💡 EXPERIMENT 5: INTERFACES & SMART DEVICE SIMULATOR               ");
        System.out.println("======================================================================");
        System.out.println("Demonstrating ControllableDevice & InternetEnabled interfaces.\n");

        boolean running = true;
        while (running) {
            System.out.println("------------------------ SMART DEVICE MENU ---------------------------");
            System.out.println("1. Power ON All Devices (via ControllableDevice[] array)");
            System.out.println("2. Display All Status Reports (Polymorphic statusReport())");
            System.out.println("3. Connect All Devices to Wi-Fi (via InternetEnabled interface)");
            System.out.println("4. Control Smart TV");
            System.out.println("5. Control Smart Fridge");
            System.out.println("6. Control Smart AC");
            System.out.println("7. Run Automated Interface Polymorphism Test");
            System.out.println("8. Exit to Main");
            System.out.println("----------------------------------------------------------------------");
            System.out.print("Select an option (1-8): ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    System.out.println("\n>>> Powering ON all devices using interface references:");
                    for (ControllableDevice dev : devices) {
                        dev.powerOn(); // Dynamic binding
                    }
                    System.out.println();
                    break;

                case "2":
                    System.out.println("\n>>> Printing Status Reports via ControllableDevice reference:");
                    for (ControllableDevice dev : devices) {
                        dev.statusReport(); // Calls overridden subclass implementation
                    }
                    System.out.println();
                    break;

                case "3":
                    System.out.println("\n>>> Connecting all appliances via InternetEnabled interface:");
                    for (ControllableDevice dev : devices) {
                        if (dev instanceof InternetEnabled) {
                            InternetEnabled wifiDev = (InternetEnabled) dev;
                            wifiDev.connectWiFi();
                        }
                    }
                    System.out.println();
                    break;

                case "4":
                    tv.switchInput("HDMI 2 (Projector)");
                    tv.statusReport();
                    break;

                case "5":
                    fridge.adjustTemperature(2);
                    fridge.statusReport();
                    break;

                case "6":
                    ac.setTemperature(19);
                    ac.setMode("Eco");
                    ac.statusReport();
                    break;

                case "7":
                    runAutomatedDeviceTests();
                    break;

                case "8":
                    running = false;
                    System.out.println("Exiting Smart Device menu.\n");
                    break;

                default:
                    System.out.println("Invalid selection. Please choose an option between 1 and 8.\n");
            }
        }
    }

    /**
     * Automated test method to showcase Experiment 5 interface concepts.
     */
    public static void runAutomatedDeviceTests() {
        System.out.println("\n======================================================================");
        System.out.println("  AUTOMATED INTERFACE POLYMORPHISM DEMONSTRATION");
        System.out.println("======================================================================");

        // 1. Interface reference pointing to SmartTV
        System.out.println("\n[Test 1] ControllableDevice reference pointing to SmartTV:");
        ControllableDevice tvRef = new SmartTV("Main Auditorium");
        tvRef.powerOn();
        tvRef.statusReport();

        // 2. Interface reference pointing to SmartFridge
        System.out.println("\n[Test 2] ControllableDevice reference pointing to SmartFridge:");
        ControllableDevice fridgeRef = new SmartFridge("Student Mess");
        fridgeRef.statusReport();

        // 3. Interface reference pointing to SmartAC
        System.out.println("\n[Test 3] ControllableDevice reference pointing to SmartAC:");
        ControllableDevice acRef = new SmartAC("Robotics Lab");
        acRef.powerOn();
        acRef.statusReport();

        // 4. Casting to InternetEnabled
        System.out.println("\n[Test 4] Invoking InternetEnabled through type verification:");
        if (tvRef instanceof InternetEnabled) {
            InternetEnabled tvWifi = (InternetEnabled) tvRef;
            tvWifi.connectWiFi("CampusNet-Auditorium");
        }

        if (acRef instanceof InternetEnabled) {
            InternetEnabled acWifi = (InternetEnabled) acRef;
            acWifi.connectWiFi("CampusNet-Lab");
        }
        System.out.println();
    }
}
