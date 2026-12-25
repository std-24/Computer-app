package com.mycompany.computer;

public class RAM {

    private int totalCapacity;
    private int usedMemory;
    private final int[] memoryCells;

    public RAM(int totalCapacity) {

        if (totalCapacity <= 0) {
            throw new IllegalArgumentException(
                "RAM capacity must be positive"
            );
        }

        this.totalCapacity = totalCapacity;
        this.usedMemory = 0;
        int cellCount = Math.max(totalCapacity * 16, 256);
        this.memoryCells = new int[cellCount];
    }

    public int getAvailableMemory() {
        return totalCapacity - usedMemory;
    }

    public void displayMemory() {
        System.out.println("Total RAM: "
                + totalCapacity + " MB");

        System.out.println("Used RAM: "
                + usedMemory + " MB");

        System.out.println("Available RAM: "
                + getAvailableMemory() + " MB");
    }

    public boolean allocateMemory(int amount) {

        if (amount <= 0 || amount > getAvailableMemory()) {
            System.out.println("Invalid memory allocation!");
            return false;
        }

        usedMemory += amount;

        System.out.println(amount
                + " MB allocated successfully.");

        return true;
    }

    public boolean releaseMemory(int amount) {

        if (amount <= 0 || amount > usedMemory) {
            System.out.println("Invalid memory release!");
            return false;
        }

        usedMemory -= amount;

        System.out.println(amount
                + " MB released successfully.");

        return true;
    }

    public void writeAddress(int address, int value)
            throws InvalidMemoryAddressException {
        if (address < 0 || address >= memoryCells.length) {
            throw new InvalidMemoryAddressException(
                    "Invalid RAM write address: " + address
            );
        }
        memoryCells[address] = value;
    }

    public int readAddress(int address)
            throws InvalidMemoryAddressException {
        if (address < 0 || address >= memoryCells.length) {
            throw new InvalidMemoryAddressException(
                    "Invalid RAM read address: " + address
            );
        }
        return memoryCells[address];
    }

    public int getTotalCapacity() {
        return totalCapacity;
    }

    public int getUsedMemory() {
        return usedMemory;
    }
}