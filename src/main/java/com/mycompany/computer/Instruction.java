package com.mycompany.computer;

public class Instruction {

    private final String opcode;
    private final Integer operand;

    public Instruction(String opcode) {
        if (opcode == null || opcode.trim().isEmpty()) {
            throw new IllegalArgumentException("Opcode cannot be empty.");
        }
        this.opcode = opcode.trim().toUpperCase();
        this.operand = null;
    }

    public Instruction(String opcode, int operand) {
        if (opcode == null || opcode.trim().isEmpty()) {
            throw new IllegalArgumentException("Opcode cannot be empty.");
        }
        this.opcode = opcode.trim().toUpperCase();
        this.operand = operand;
    }

    public String getOpcode() {
        return opcode;
    }

    public Integer getOperand() {
        return operand;
    }

    @Override
    public String toString() {
        return operand == null ? opcode : opcode + " " + operand;
    }
}
