
package com.mycompany.computer;

public class CPU {
   
    private String model;
    private int numberOfCores;
    private double clockSpeed;
    private double accumulator;
    private int programCounter;

    public CPU(String model, int numberOfCores,
               double clockSpeed) {

        if (model == null || model.isEmpty()
                || numberOfCores <= 0
                || clockSpeed <= 0) {
            throw new IllegalArgumentException(
                "Invalid CPU specifications"
            );
        }

        this.model = model;
        this.numberOfCores = numberOfCores;
        this.clockSpeed = clockSpeed;
        this.accumulator = 0;
        this.programCounter = 0;
    }

    public void displaySpecifications() {
        System.out.println("CPU Model: " + model);
        System.out.println("Number of Cores: " + numberOfCores);
        System.out.println("Clock Speed: " + clockSpeed + " GHz");
    }

    public void resetRegisters() {
        accumulator = 0;
        programCounter = 0;
        System.out.println("CPU registers reset successfully.");
    }

    public double getAccumulator() {
        return accumulator;
    }

    public int getProgramCounter() {
        return programCounter;
    }

    public String getModel() {
        return model;
    }

    public int getNumberOfCores() {
        return numberOfCores;
    }

    public double getClockSpeed() {
        return clockSpeed;
    }
}
