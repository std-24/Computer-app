
package com.mycompany.computer;


public class Storage {
    
    private String deviceName;
    private int totalCapacity;
    private int usedCapacity;

    public Storage(String deviceName, int totalCapacity) {

        if (deviceName == null || deviceName.isEmpty()
                || totalCapacity <= 0) {
            throw new IllegalArgumentException(
                "Invalid storage specifications"
            );
        }

        this.deviceName = deviceName;
        this.totalCapacity = totalCapacity;
        this.usedCapacity = 0;
    }

    public int getAvailableSpace() {
        return totalCapacity - usedCapacity;
    }

    public void displaySpecifications() {

        System.out.println("Storage Device: " + deviceName);

        System.out.println("Total Capacity: "
                + totalCapacity + " GB");

        System.out.println("Used Capacity: "
                + usedCapacity + " GB");

        System.out.println("Available Space: "
                + getAvailableSpace() + " GB");
    }

    public boolean storeData(int amount) {

        if (amount <= 0 || amount > getAvailableSpace()) {
            System.out.println("Invalid storage operation!");
            return false;
        }

        usedCapacity += amount;

        System.out.println(amount
                + " GB stored successfully.");

        return true;
    }

    public boolean removeData(int amount) {

        if (amount <= 0 || amount > usedCapacity) {
            System.out.println("Invalid remove operation!");
            return false;
        }

        usedCapacity -= amount;

        System.out.println(amount
                + " GB removed successfully.");

        return true;
    }

    public String getDeviceName() {
        return deviceName;
    }

    public int getTotalCapacity() {
        return totalCapacity;
    }

    public int getUsedCapacity() {
        return usedCapacity;
    }
}

