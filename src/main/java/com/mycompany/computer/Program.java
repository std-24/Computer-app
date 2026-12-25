package com.mycompany.computer;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Program {

    private final String name;
    private final int requiredMemory;
    private final List<Instruction> instructions;

    public Program(String name, int requiredMemory) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Program name cannot be empty.");
        }
        if (requiredMemory <= 0) {
            throw new IllegalArgumentException("Required memory must be positive.");
        }
        this.name = name;
        this.requiredMemory = requiredMemory;
        this.instructions = new ArrayList<>();
    }

    public void addInstruction(Instruction instruction) {
        if (instruction == null) {
            throw new IllegalArgumentException("Instruction cannot be null.");
        }
        instructions.add(instruction);
    }

    public String getName() {
        return name;
    }

    public int getRequiredMemory() {
        return requiredMemory;
    }

    public List<Instruction> getInstructions() {
        return Collections.unmodifiableList(instructions);
    }

    public int size() {
        return instructions.size();
    }
}