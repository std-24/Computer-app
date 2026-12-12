
package com.mycompany.computer;


public class Keyboard implements Connectable {

    private boolean connected;

    public Keyboard() {
        connected = false;
    }

    @Override
    public void connect() {
        connected = true;
        System.out.println("Keyboard connected successfully.");
    }

    @Override
    public void disconnect() {
        connected = false;
        System.out.println("Keyboard disconnected.");
    }

    @Override
    public String getDeviceName() {
        return "Keyboard";
    }

    public void typeText() {
        if (connected) {
            System.out.println("Keyboard is ready for typing.");
        } else {
            System.out.println("Keyboard is not connected.");
        }
    }
}
