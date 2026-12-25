package com.mycompany.computer;

public class ComputerException extends Exception {

    public ComputerException(String message) {
        super(message);
    }

    public ComputerException(String message, Throwable cause) {
        super(message, cause);
    }
}
