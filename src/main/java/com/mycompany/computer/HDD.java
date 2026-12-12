
package com.mycompany.computer;

public class HDD extends Storage {

    public HDD(int totalCapacity) {
        super("HDD", totalCapacity);
    }

    @Override
    public void readData(int amount) {
        if (amount <= 0 || amount > getUsedCapacity()) {
            System.out.println("Invalid read operation!");
            return;
        }

        System.out.println("Reading " + amount + " GB from HDD.");
        System.out.println("HDD access speed: Slow.");
    }

    @Override
    public void writeData(int amount) {
        System.out.println("Writing data to HDD...");
        storeData(amount);
    }
}
