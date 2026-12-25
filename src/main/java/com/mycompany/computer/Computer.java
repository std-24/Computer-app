package com.mycompany.computer;

import java.util.ArrayList;
import java.util.List;

public class Computer {

    private String name;
    private CPU cpu;
    private RAM ram;
    private Storage storage;
    private boolean isOn;

    private List<Connectable> devices;

    public Computer(String name, CPU cpu,
                    RAM ram, Storage storage) {

        if (name == null || name.isEmpty()
                || cpu == null || ram == null
                || storage == null) {
            throw new IllegalArgumentException(
                "Invalid computer configuration"
            );
        }

        this.name = name;
        this.cpu = cpu;
        this.ram = ram;
        this.storage = storage;
        this.isOn = false;

        devices = new ArrayList<>();
    }

    public void powerOn() {
        if (isOn) {
            System.out.println("Computer is already ON.");
            return;
        }

        isOn = true;
        System.out.println("Computer powered ON.");
    }

    public void shutDown() {
        if (!isOn) {
            System.out.println("Computer is already OFF.");
            return;
        }

        isOn = false;
        System.out.println("Computer shut down successfully.");
    }

    public boolean isOn() {
        return isOn;
    }

    public void displayPowerStatus() {
        System.out.println("Power Status: "
                + (isOn ? "ON" : "OFF"));
    }

    public void displaySpecifications() {
        System.out.println("\n===== Computer Specifications =====");

        System.out.println("Computer Name: " + name);

        System.out.println("\n--- CPU ---");
        cpu.displaySpecifications();

        System.out.println("\n--- RAM ---");
        ram.displayMemory();

        System.out.println("\n--- Storage ---");
        storage.displaySpecifications();

        System.out.println("\n--- Power Status ---");
        displayPowerStatus();
    }

    public void connectDevice(Connectable device) {
        if (device == null) {
            System.out.println("Invalid device.");
            return;
        }

        if (devices.contains(device)) {
            System.out.println("Device is already connected.");
            return;
        }

        devices.add(device);
        device.connect();
    }

    public void disconnectDevice(Connectable device) {
        if (device == null || !devices.contains(device)) {
            System.out.println("Device is not connected.");
            return;
        }

        device.disconnect();
        devices.remove(device);
    }

    public void displayConnectedDevices() {
        System.out.println("\n--- Connected Devices ---");

        if (devices.isEmpty()) {
            System.out.println("No devices connected.");
            return;
        }

        for (Connectable device : devices) {
            System.out.println(device.getDeviceName());
        }
    }

    public boolean replaceCPU(CPU newCPU) {
        if (isOn) {
            System.out.println(
                "Turn OFF the computer before replacing CPU."
            );
            return false;
        }

        if (newCPU == null) {
            System.out.println("Invalid CPU.");
            return false;
        }

        cpu = newCPU;
        System.out.println("CPU replaced successfully.");
        return true;
    }

    public boolean upgradeRAM(RAM newRAM) {
        if (isOn) {
            System.out.println(
                "Turn OFF the computer before upgrading RAM."
            );
            return false;
        }

        if (newRAM == null) {
            System.out.println("Invalid RAM.");
            return false;
        }

        ram = newRAM;
        System.out.println("RAM upgraded successfully.");
        return true;
    }

    public boolean replaceStorage(Storage newStorage) {
        if (isOn) {
            System.out.println(
                "Turn OFF the computer before replacing storage."
            );
            return false;
        }

        if (newStorage == null) {
            System.out.println("Invalid storage.");
            return false;
        }

        storage = newStorage;
        System.out.println("Storage replaced successfully.");
        return true;
    }

    public void readStorage(int amount) {
        storage.readData(amount);
    }

    public void writeStorage(int amount) {
        storage.writeData(amount);
    }

    public void runProgram(Program program) throws ComputerException {
        if (program == null) {
            throw new InvalidInstructionException("Program cannot be null.");
        }

        if (!isOn) {
            throw new ComputerPoweredOffException(
                    "Cannot execute program '" + program.getName()
                    + "' while computer is OFF."
            );
        }

        int requiredMem = program.getRequiredMemory();
        if (requiredMem <= 0 || requiredMem > ram.getAvailableMemory()) {
            throw new InsufficientMemoryException(
                    "Insufficient RAM for program '" + program.getName()
                    + "'. Required: " + requiredMem
                    + " MB, Available: " + ram.getAvailableMemory() + " MB."
            );
        }

        System.out.println("Program: " + program.getName());
        System.out.println("Loading program into RAM...");

        boolean allocated = false;
        try {
            allocated = ram.allocateMemory(requiredMem);
            if (!allocated) {
                throw new InsufficientMemoryException(
                        "Failed to allocate RAM for program."
                );
            }
            cpu.executeProgram(program, ram);
        } finally {
            if (allocated) {
                ram.releaseMemory(requiredMem);
                System.out.println("Memory released.");
            }
        }
    }

    public CPU getCPU() {
        return cpu;
    }

    public RAM getRAM() {
        return ram;
    }

    public Storage getStorage() {
        return storage;
    }

    public String getName() {
        return name;
    }
}