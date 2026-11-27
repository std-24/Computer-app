
package com.mycompany.computer;

import java.util.Scanner;

public class Main {


    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        CPU cpu = new CPU("Intel Core i5", 4, 3.2);
        RAM ram = new RAM(16);
        Storage storage = new Storage("SSD", 512);

        Computer computer = new Computer(
                "My Computer", cpu, ram, storage);

        int choice;

        do {
            System.out.println("\n===== COMPUTER SYSTEM SIMULATOR =====");
            System.out.println("1. Power ON");
            System.out.println("2. Power OFF");
            System.out.println("3. Display Specifications");
            System.out.println("4. Display Power Status");
            System.out.println("5. Display RAM Information");
            System.out.println("6. Allocate RAM");
            System.out.println("7. Release RAM");
            System.out.println("8. Display Storage");
            System.out.println("9. Store Data");
            System.out.println("10. Remove Data");
            System.out.println("11. Reset CPU Registers");
            System.out.println("0. Exit");

            System.out.print("Enter your choice: ");
            choice = input.nextInt();

            switch (choice) {

                case 1:
                    computer.powerOn();
                    break;

                case 2:
                    computer.shutDown();
                    break;

                case 3:
                    computer.displaySpecifications();
                    break;

                case 4:
                    computer.displayPowerStatus();
                    break;

                case 5:
                    computer.getRAM().displayMemory();
                    break;
                    
                    case 6:
                    System.out.print("Enter memory amount: ");
                    int allocate = input.nextInt();

                    if (computer.getRAM().allocateMemory(allocate)) {
                        System.out.println("Memory allocated successfully!");
                    } else {
                        System.out.println("Invalid allocation!");
                    }
                    break;

                case 7:
                    System.out.print("Enter memory amount: ");
                    int release = input.nextInt();

                    if (computer.getRAM().releaseMemory(release)) {
                        System.out.println("Memory released successfully!");
                    } else {
                        System.out.println("Invalid release!");
                    }
                    break;

                case 8:
                    computer.getStorage().displaySpecifications();
                    System.out.println("Available Space: "
                            + computer.getStorage().getAvailableSpace());
                    break;

                case 9:
                    System.out.print("Enter data size: ");
                    int store = input.nextInt();
                    computer.getStorage().storeData(store);
                    break;

                case 10:
                    System.out.print("Enter data size: ");
                    int remove = input.nextInt();
                    computer.getStorage().removeData(remove);
                    break;

                case 11:
                    computer.getCPU().resetRegisters();
                    System.out.println("CPU registers reset successfully!");
                    break;

                case 0:
                    System.out.println("Program terminated.");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 0);

        input.close();
    }
}

            
