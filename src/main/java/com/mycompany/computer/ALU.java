package com.mycompany.computer;

public class ALU {

    public double add(double accumulator, double value) {
        return accumulator + value;
    }

    public double subtract(double accumulator, double value) {
        return accumulator - value;
    }

    public double divide(double accumulator, double value) throws InvalidInstructionException {
        if (value == 0) {
            throw new InvalidInstructionException("Division by zero is not allowed.");
        }
        return accumulator / value;
    }
}
