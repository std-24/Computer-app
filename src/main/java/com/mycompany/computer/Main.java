package com.mycompany.computer;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        CPU cpu = new CPU("Intel Core i5", 4, 3.2);
        RAM ram = new RAM(16);
        Storage storage = new SSD(512);

        Computer computer = new Computer("My Computer", cpu, ram, storage);

        Printer printer = new Printer();
        Keyboard keyboard = new Keyboard();

        int choice = -1;

        do {
            System.out.println("\n===== COMPUTER SYSTEM SIMULATOR =====");

            System.out.println("\n--- Phase 1 ---");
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

            System.out.println("\n--- Phase 2 ---");
            System.out.println("12. Read Data");
            System.out.println("13. Write Data");
            System.out.println("14. Connect Printer");
            System.out.println("15. Disconnect Printer");
            System.out.println("16. Connect Keyboard");
            System.out.println("17. Disconnect Keyboard");
            System.out.println("18. Display Connected Devices");
            System.out.println("19. Print Document");
            System.out.println("20. Type Text");
            System.out.println("21. Replace CPU");
            System.out.println("22. Upgrade RAM");
            System.out.println("23. Replace Storage");

            System.out.println("\n--- Phase 3 ---");
            System.out.println("24. Run Sample Calculator Program");
            System.out.println("25. Test Powered-Off Exception");
            System.out.println("26. Test Insufficient Memory Exception");
            System.out.println("27. Test Runtime Error (DIV 0 / Memory Address)");

            System.out.println("\n0. Exit");
            System.out.print("\nEnter your choice: ");

            try {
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
                        computer.getRAM().allocateMemory(allocate);
                        break;

                    case 7:
                        System.out.print("Enter memory amount: ");
                        int release = input.nextInt();
                        computer.getRAM().releaseMemory(release);
                        break;

                    case 8:
                        computer.getStorage().displaySpecifications();
                        break;

                    case 9:
                        System.out.print("Enter data size to store (GB): ");
                        int store = input.nextInt();
                        computer.getStorage().storeData(store);
                        break;

                    case 10:
                        System.out.print("Enter data size to remove (GB): ");
                        int remove = input.nextInt();
                        computer.getStorage().removeData(remove);
                        break;

                    case 11:
                        computer.getCPU().resetRegisters();
                        break;

                    case 12:
                        System.out.print("Enter amount to read (GB): ");
                        int read = input.nextInt();
                        computer.readStorage(read);
                        break;

                    case 13:
                        System.out.print("Enter amount to write (GB): ");
                        int write = input.nextInt();
                        computer.writeStorage(write);
                        break;

                    case 14:
                        computer.connectDevice(printer);
                        break;

                    case 15:
                        computer.disconnectDevice(printer);
                        break;

                    case 16:
                        computer.connectDevice(keyboard);
                        break;

                    case 17:
                        computer.disconnectDevice(keyboard);
                        break;

                    case 18:
                        computer.displayConnectedDevices();
                        break;

                    case 19:
                        printer.printDocument();
                        break;

                    case 20:
                        keyboard.typeText();
                        break;

                    case 21:
                        CPU newCPU = new CPU("Intel Core i7", 8, 4.0);
                        computer.replaceCPU(newCPU);
                        break;

                    case 22:
                        RAM newRAM = new RAM(32);
                        computer.upgradeRAM(newRAM);
                        break;

                    case 23:
                        System.out.println("Choose Storage Type:");
                        System.out.println("1. HDD");
                        System.out.println("2. SSD");
                        int storageChoice = input.nextInt();

                        System.out.print("Enter capacity in GB: ");
                        int capacity = input.nextInt();

                        if (storageChoice == 1) {
                            computer.replaceStorage(new HDD(capacity));
                        } else if (storageChoice == 2) {
                            computer.replaceStorage(new SSD(capacity));
                        } else {
                            System.out.println("Invalid storage type!");
                        }
                        break;

                    case 24: {
                        Program calcProgram = new Program("Calculator", 4);
                        calcProgram.addInstruction(new Instruction("LOAD", 10));
                        calcProgram.addInstruction(new Instruction("ADD", 20));
                        calcProgram.addInstruction(new Instruction("SUB", 5));
                        calcProgram.addInstruction(new Instruction("STORE", 100));
                        calcProgram.addInstruction(new Instruction("PRINT"));
                        calcProgram.addInstruction(new Instruction("HALT"));

                        boolean completed = runWithRecovery(computer, calcProgram);
                        if (completed) {
                            System.out.println("RAM[100] value: " + computer.getRAM().readAddress(100));
                        }
                        break;
                    }

                    case 25: {
                        if (computer.isOn()) {
                            computer.shutDown();
                        }
                        Program testOff = new Program("OffTest", 2);
                        testOff.addInstruction(new Instruction("LOAD", 5));
                        testOff.addInstruction(new Instruction("HALT"));

                        runWithRecovery(computer, testOff);
                        break;
                    }

                    case 26: {
                        Program heavyProgram = new Program("HeavyProgram", 999);
                        heavyProgram.addInstruction(new Instruction("LOAD", 1));
                        heavyProgram.addInstruction(new Instruction("HALT"));

                        runWithRecovery(computer, heavyProgram);
                        break;
                    }

                    case 27: {
                        System.out.println("Choose error test:");
                        System.out.println("1. Divide by zero");
                        System.out.println("2. Invalid memory address");
                        int errChoice = input.nextInt();

                        Program errProgram = new Program("ErrorTest", 2);
                        errProgram.addInstruction(new Instruction("LOAD", 10));
                        if (errChoice == 1) {
                            errProgram.addInstruction(new Instruction("DIV", 0));
                        } else {
                            errProgram.addInstruction(new Instruction("STORE", -5));
                        }
                        errProgram.addInstruction(new Instruction("HALT"));

                        runWithRecovery(computer, errProgram);
                        break;
                    }

                    case 0:
                        System.out.println("Program terminated.");
                        break;

                    default:
                        System.out.println("Invalid choice!");
                }

            } catch (InputMismatchException e) {
                System.out.println("\nException: " + e.getClass().getSimpleName());
                System.out.println("Invalid input! Please enter a valid number.");
                System.out.flush();
                input.nextLine();
                choice = -1;
            } catch (ComputerException e) {
                System.out.println("\nException: " + e.getClass().getSimpleName());
                System.out.println("System Error: " + e.getMessage());
                System.out.flush();
            }

        } while (choice != 0);

        input.close();
    }

    private static boolean runWithRecovery(Computer computer, Program program) {
        try {
            computer.runProgram(program);
            return true;
        } catch (ComputerPoweredOffException e) {
            logException("[Power Error]", e);
        } catch (InsufficientMemoryException e) {
            logException("[Memory Error]", e);
        } catch (InvalidMemoryAddressException e) {
            logException("[Address Error]", e);
        } catch (InvalidInstructionException e) {
            logException("[Instruction Error]", e);
        } catch (ComputerException e) {
            logException("[Computer Error]", e);
        }
        return false;
    }

    private static void logException(String prefix, ComputerException e) {
        System.out.println("\nException: " + e.getClass().getSimpleName());
        System.out.println(prefix + " " + e.getMessage());
        System.out.flush();
    }
}