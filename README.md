# Computer Simulation Project - Phase 2

This repository contains our updated Java code and UML Class Diagram for Phase 2 of the MiniComputer project (CS351).

## What Changed in Phase 2
- **Storage & Drives (`Storage`, `HDD`, `SSD`):** Updated `Storage` to be an abstract class with abstract read/write methods, and added `HDD` and `SSD` subclasses with their own read/write behavior.
- **Peripherals (`Connectable`, `Printer`, `Keyboard`):** Added the `Connectable` interface and implemented it in `Printer` and `Keyboard` for connecting, disconnecting, and listing devices.
- **`Computer` & `Main` Updates:** Updated `Computer` to work with `Storage` and `List<Connectable>`, support hardware replacement/upgrades with power state checks, and updated `Main` to test the Phase 2 features.
- **Unchanged Components:** `CPU` and `RAM` remained as implemented in Phase 1.

## Project Structure
- `src/main/java/com/mycompany/computer/` — Java source files for the project.
- `UML Computer.png` — Updated UML Class Diagram for Phase 2.

