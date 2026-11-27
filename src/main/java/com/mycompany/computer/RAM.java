
package com.mycompany.computer;


   public class RAM {

    private int totalCapacity;
    private int usedMemory;

    public RAM(int totalCapacity) {

        if (totalCapacity <= 0) {
            throw new IllegalArgumentException(
                "RAM capacity must be positive"
            );
        }

        this.totalCapacity = totalCapacity;
        this.usedMemory = 0;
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

    public int getTotalCapacity() {
        return totalCapacity;
    }

    public int getUsedMemory() {
        return usedMemory;
    }
}