
package com.mycompany.computer;


public class Printer implements Connectable {

    private boolean connected;

    public Printer() {
        connected = false;
    }

    @Override
    public void connect() {
        connected = true;
        System.out.println("Printer connected successfully.");
    }

    @Override
    public void disconnect() {
        connected = false;
        System.out.println("Printer disconnected.");
    }

    @Override
    public String getDeviceName() {
        return "Printer";
    }

    public void printDocument() {
        if (connected) {
            System.out.println("Printer is printing a document.");
        } else {
            System.out.println("Printer is not connected.");
        }
    }
}