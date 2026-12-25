# MiniComputer System Simulator

A Java console application built in NetBeans under the `com.mycompany.computer` package, modeling a simplified computer system across three phases (Hardware, Storage & Peripherals, and Execution & Exception Handling) with an interactive menu in `Main`.

> **Note:** This version represents the comprehensive final revision of the project, consolidating and refining all Phase 1 and Phase 2 requirements and adding **Phase 3** (program execution and exception handling).

## UML Class Diagram

![UML Class Diagram](UML%20Computer.jpeg)

## Project Structure (18 Classes)

- **Core & Execution:** `Main`, `Computer`, `CPU`, `ALU`, `RAM`, `Program`, `Instruction`
- **Storage & Abstraction:** `Storage` (abstract), `HDD`, `SSD`
- **Peripherals & Interface:** `Connectable` (interface), `Printer`, `Keyboard`
- **Custom Exceptions:** `ComputerException`, `ComputerPoweredOffException`, `InsufficientMemoryException`, `InvalidMemoryAddressException`, `InvalidInstructionException`

## Phases & Features

- **Phase 1 (Hardware & Basics):** Powering the system on/off, displaying specifications and power status, managing RAM (`allocateMemory`, `releaseMemory`, `displayMemory`), storing/removing data on storage, and resetting CPU registers (`resetRegisters`).
- **Phase 2 (Peripherals & Upgrades):** Reading and writing via `Storage` (`HDD`/`SSD`), connecting, disconnecting, and listing peripherals through `Connectable` (`Printer`, `Keyboard`), and replacing/upgrading `CPU`, `RAM`, and `Storage` while powered off.
- **Phase 3 (Execution & Recovery):** Building programs from instructions (`LOAD`, `ADD`, `SUB`, `DIV`, `STORE`, `PRINT`, `HALT`), executing them via `CPU` with `ALU`, validating power state, memory, and addresses, and releasing memory in `finally` with recovery via `runWithRecovery` in `Main`.

## Sample Menu Tests

- **24:** Run the `Calculator` sample program and inspect `RAM[100]`.
- **25:** Test `ComputerPoweredOffException` while the computer is off.
- **26:** Test `InsufficientMemoryException` with a program exceeding available RAM.
- **27:** Test runtime errors (division by zero or an invalid memory address such as `-5`).
