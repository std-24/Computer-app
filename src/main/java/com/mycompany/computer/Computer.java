
package com.mycompany.computer;


public class Computer {
  
    private String name;
    private CPU cpu;
    private RAM ram;
    private Storage storage;
    private boolean isOn;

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

    public void displayPowerStatus() {

        if (isOn) {
            System.out.println("Power Status: ON");
        } else {
            System.out.println("Power Status: OFF");
        }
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

