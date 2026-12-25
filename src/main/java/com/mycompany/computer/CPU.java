package com.mycompany.computer;

import java.util.List;

public class CPU {

    private String model;
    private int numberOfCores;
    private double clockSpeed;
    private double accumulator;
    private int programCounter;
    private final ALU alu;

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
        this.alu = new ALU();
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

    public void executeProgram(Program program, RAM ram)
            throws InvalidInstructionException, InvalidMemoryAddressException {

        if (program == null) {
            throw new InvalidInstructionException("Cannot execute a null program.");
        }
        if (ram == null) {
            throw new InvalidMemoryAddressException("RAM reference is null.");
        }

        List<Instruction> instructions = program.getInstructions();
        resetRegisters();
        System.out.println("Starting CPU execution...");

        boolean halted = false;

        while (!halted) {
            if (programCounter < 0 || programCounter >= instructions.size()) {
                throw new InvalidInstructionException(
                        "Program counter out of bounds (" + programCounter
                        + ") without HALT."
                );
            }

            // 1. Fetch
            Instruction current = instructions.get(programCounter);

            // 2. Decode & 3/4. Execute & Update
            String opcode = current.getOpcode();
            Integer operand = current.getOperand();

            switch (opcode) {
                case "LOAD":
                    if (operand == null) {
                        throw new InvalidInstructionException("LOAD requires an operand.");
                    }
                    accumulator = operand;
                    programCounter++;
                    break;

                case "ADD":
                    if (operand == null) {
                        throw new InvalidInstructionException("ADD requires an operand.");
                    }
                    accumulator = alu.add(accumulator, operand);
                    programCounter++;
                    break;

                case "SUB":
                    if (operand == null) {
                        throw new InvalidInstructionException("SUB requires an operand.");
                    }
                    accumulator = alu.subtract(accumulator, operand);
                    programCounter++;
                    break;

                case "DIV":
                    if (operand == null) {
                        throw new InvalidInstructionException("DIV requires an operand.");
                    }
                    accumulator = alu.divide(accumulator, operand);
                    programCounter++;
                    break;

                case "STORE":
                    if (operand == null) {
                        throw new InvalidInstructionException(
                                "STORE requires a memory address."
                        );
                    }
                    ram.writeAddress(operand, (int) Math.round(accumulator));
                    programCounter++;
                    break;

                case "PRINT":
                    if (accumulator == Math.rint(accumulator)) {
                        System.out.println("Output: " + (long) accumulator);
                    } else {
                        System.out.println("Output: " + accumulator);
                    }
                    programCounter++;
                    break;

                case "HALT":
                    programCounter++;
                    halted = true;
                    break;

                default:
                    throw new InvalidInstructionException(
                            "Unsupported instruction: " + opcode
                    );
            }
        }

        System.out.println("Program completed successfully.");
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