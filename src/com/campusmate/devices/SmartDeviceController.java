package com.campusmate.devices;

import com.campusmate.device.ControllableDevice;
import com.campusmate.device.InternetEnabled;
import com.campusmate.device.SmartAC;
import com.campusmate.device.SmartFridge;
import com.campusmate.device.SmartTV;

import java.util.ArrayList;
import java.util.List;

/**
 * Experiment 7: User-Defined Packages (Package: com.campusmate.devices)
 * 
 * Demonstrates:
 * - Declaring user-defined package 'com.campusmate.devices'
 * - Importing classes across different packages ('import com.campusmate.device.*')
 * - Managing campus IoT device inventory
 */
public class SmartDeviceController {
    private final List<ControllableDevice> managedDevices = new ArrayList<>();

    public SmartDeviceController() {
        // Populate standard campus devices
        managedDevices.add(new SmartTV("Seminar Hall 1"));
        managedDevices.add(new SmartFridge("Campus Cafeteria"));
        managedDevices.add(new SmartAC("Computer Lab 3"));
    }

    public void addDevice(ControllableDevice device) {
        managedDevices.add(device);
    }

    public void powerOnAll() {
        System.out.println(">>> [com.campusmate.devices.SmartDeviceController] Powering ON all devices:");
        for (ControllableDevice dev : managedDevices) {
            dev.powerOn();
        }
    }

    public void connectAllToWiFi(String networkSsid) {
        System.out.println(">>> [com.campusmate.devices.SmartDeviceController] Connecting IoT devices to Wi-Fi:");
        for (ControllableDevice dev : managedDevices) {
            if (dev instanceof InternetEnabled) {
                ((InternetEnabled) dev).connectWiFi(networkSsid);
            }
        }
    }

    public void printAllStatusReports() {
        System.out.println(">>> [com.campusmate.devices.SmartDeviceController] All Device Status Reports:");
        for (ControllableDevice dev : managedDevices) {
            dev.statusReport();
        }
    }

    public List<ControllableDevice> getManagedDevices() {
        return managedDevices;
    }
}
