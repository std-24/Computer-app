
package com.mycompany.computer;

public class SSD extends Storage {

    public SSD(int totalCapacity) {
        super("SSD", totalCapacity);
    }

    @Override
    public void readData(int amount) {
        if (amount <= 0 || amount > getUsedCapacity()) {
            System.out.println("Invalid read operation!");
            return;
        }

        System.out.println("Reading " + amount + " GB from SSD.");
        System.out.println("SSD access speed: Fast.");
    }

    @Override
    public void writeData(int amount) {
        System.out.println("Writing data to SSD...");
        storeData(amount);
    }
}