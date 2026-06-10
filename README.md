# 🅿️ Smart Parking System

### A Console-Based Java Application | Object-Oriented Design

*A clean, well-structured Java project demonstrating real-world application of OOP principles, exception handling, and interface-driven architecture.*
 
---

## 📌 Overview

The **Smart Parking System** is a command-line Java application that models the complete lifecycle of a vehicle in a parking lot — from entry to exit, including slot assignment, ticket generation, duration calculation, and payment processing.

The project is designed with a strong focus on **code quality, object-oriented principles, and maintainability**. Every class has a single responsibility. Every piece of data lives exactly where it belongs. Every error is handled explicitly through typed custom exceptions.
 
---

## ✨ Core Features

- **Vehicle Parking** — Assigns the next available slot based on vehicle type
- **Ticket Generation** — Issues a unique ticket with slot number and entry timestamp
- **Real-time Fee Calculation** — Computes charges based on actual parking duration and vehicle-type hourly rate
- **Vehicle Exit & Payment** — Records exit time, calculates fee, generates a payment receipt
- **Duplicate Detection** — Prevents the same vehicle from being parked more than once
- **Slot Availability Display** — Shows remaining slots per vehicle category after each operation
- **Graceful Error Handling** — All invalid inputs and business rule violations are handled with meaningful messages; the application never crashes
---

## 🗂️ Project Structure

```
smart_parking/
└── src/
    ├── Main.java                        ← Application entry point and user interface
    │
    ├── model/
    │   ├── VehicleType.java             ← Enum defining vehicle categories and hourly rates
    │   ├── Vehicle.java                 ← Immutable vehicle entity (plate number + type)
    │   ├── ParkingSlot.java             ← Represents a single physical parking space
    │   ├── ParkingTicket.java           ← Issued on entry; records time and computes duration
    │   └── Payment.java                 ← Receipt generated on vehicle exit
    │
    ├── services/
    │   ├── IParkingService.java         ← Service contract (interface)
    │   └── ParkingManager.java          ← Concrete implementation of the service contract
    │
    └── exceptions/
        └── CustomExceptions.java        ← Domain-specific typed exception classes
```
 
---

## 🎓 Object-Oriented Principles Applied

| Principle / Concept | Implementation |
|---|---|
| **Encapsulation** | All fields are `private`; access is controlled through getters and setters |
| **Immutability** | Core identity fields declared `final` in `Vehicle`, `ParkingTicket`, and `ParkingSlot` |
| **Inheritance** | Custom exception classes extend `RuntimeException` |
| **Polymorphism** | `Main` holds an `IParkingService` reference; the concrete class can be swapped at any time |
| **Abstraction** | `IParkingService` defines the contract; implementation details are hidden inside `ParkingManager` |
| **Single Responsibility** | Each class has one clearly defined purpose |
| **Open / Closed Principle** | New parking implementations can be added without modifying existing code |
| **Dependency Inversion** | High-level module (`Main`) depends on the abstraction, not the concrete class |
| **High Cohesion** | Business logic lives with the data it operates on (e.g., duration calculation inside `ParkingTicket`) |
| **Fail Fast** | Input validation is performed at object construction time with immediate, clear exceptions |
| **Thread Safety** | `AtomicInteger` used for all auto-generated ID counters |
 
---

## 🏗️ Architecture Overview

```
┌─────────────────────────────────────────────────────────┐
│                        Main.java                        │
│              (User Interface & Coordination)            │
└────────────────────────┬────────────────────────────────┘
                         │ depends on (interface)
                         ▼
┌─────────────────────────────────────────────────────────┐
│               <<interface>> IParkingService             │
│         park()  |  exit()  |  getAvailableSlotCount()   │
└────────────────────────┬────────────────────────────────┘
                         │ implements
                         ▼
┌─────────────────────────────────────────────────────────┐
│                   ParkingManager                        │
│   List<ParkingSlot>  |  List<ParkingTicket>             │
│   AtomicInteger ticketCounter                           │
└──────┬───────────────────────────────────┬──────────────┘
       │                                   │
       ▼                                   ▼
┌──────────────┐                  ┌─────────────────────┐
│ ParkingSlot  │                  │   ParkingTicket      │
│──────────────│                  │─────────────────────│
│ slotNumber   │                  │ ticketId             │
│ slotType     │                  │ vehicle              │
│ isOccupied   │                  │ assignedSlot         │
│ parkedVehicle│                  │ entryTime            │
└──────┬───────┘                  │ exitTime             │
       │                          └──────────┬──────────┘
       ▼                                     ▼
┌──────────────┐                  ┌─────────────────────┐
│   Vehicle    │                  │      Payment         │
│──────────────│                  │─────────────────────│
│ vehicleNumber│                  │ paymentId            │
│ vehicleType  │                  │ amount               │
└──────┬───────┘                  │ status               │
       ▼                          └─────────────────────┘
┌──────────────┐
│ VehicleType  │  ← enum
│──────────────│
│ CAR   ₹20/hr │
│ BIKE  ₹10/hr │
│ SCOOTER ₹10/hr│
│ TRUCK ₹50/hr │
└──────────────┘
```
 
---

## 🚀 Getting Started

### Prerequisites

- **Java Development Kit (JDK) 17** or higher
- A terminal / command prompt **or** any Java-supported IDE
### Installation

```bash
# Clone the repository
git clone https://github.com/your-username/smart-parking-system.git
 
# Navigate into the project
cd smart-parking-system/smart_parking/src
```
 
---

## ▶️ Running the Application

### Option A — Compile & Run via Terminal

```bash
# From the src/ directory — compile all files at once
find . -name "*.java" | xargs javac
 
# Run the application
java Main
```

### Option B — IntelliJ IDEA

1. Open IntelliJ IDEA → `File` → `Open` → select the `smart_parking` folder
2. Right-click the `src/` directory → **Mark Directory as** → **Sources Root**
3. Open `Main.java` → click the **▶ Run** button
### Option C — VS Code

1. Install the **Extension Pack for Java** from the VS Code marketplace
2. Open the `smart_parking` folder
3. Open `Main.java` → click **Run** above the `main` method
---

## 🖥️ Application Walkthrough

```
===============================
     Smart Parking System
===============================
1. Park vehicle
2. Remove vehicle (exit)
3. Exit program
Enter your choice: 1
 
--- Park Vehicle ---
Select vehicle type:
  1. Car     (Rs.20/hr)
  2. Bike    (Rs.10/hr)
  3. Scooter (Rs.10/hr)
  4. Truck   (Rs.50/hr)
Enter choice: 1
Enter vehicle number (e.g. MH12AB1234): GJ05AB9999
 
  Vehicle parked successfully!
  Ticket ID   : 1
  Slot Number : 3
  Entry Time  : 2026-06-09T14:35:22
  Rate        : Rs.20/hr
  Remaining Car slots: 9
 
Enter your choice: 2
 
--- Remove Vehicle ---
Enter Ticket ID: 1
 
  Vehicle removed successfully!
  Payment ID  : 1
  Amount Due  : Rs.40.00
  Status      : COMPLETED
  Paid At     : 2026-06-09T16:35:10
 
  Thank you! Have a safe journey.
```
 
---

## 🚗 Vehicle Categories & Pricing

| Category | Hourly Rate | Default Slot Allocation (20-slot lot) |
|---|---|---|
| 🚗 Car | ₹20 / hour | 10 slots — 50% |
| 🏍️ Bike | ₹10 / hour | 4 slots — 20% |
| 🛵 Scooter | ₹10 / hour | 2 slots — 10% |
| 🚛 Truck | ₹50 / hour | 4 slots — 20% |

> Minimum billing period is **1 hour**, consistent with standard parking lot policy.
> All rates are defined directly in the `VehicleType` enum — a single location to update pricing across the entire system.
 
---

## 📦 Module Descriptions

### `VehicleType.java`
An `enum` that defines the four supported vehicle categories. Each constant carries its own `hourlyRate` and `displayName` as immutable fields, keeping rate logic co-located with the type definition.

### `Vehicle.java`
An immutable entity class representing a real-world vehicle. Both fields are `final`. The constructor normalises and validates the plate number immediately. Implements `equals()` and `hashCode()` based on plate number — required for duplicate detection in Java collections.

### `ParkingSlot.java`
Models a single physical parking space. The slot number and type are fixed at creation (`final`). Occupancy state is mutable and updated on park and exit operations.

### `ParkingTicket.java`
Issued when a vehicle enters. Stores the assigned slot, entry time, and — once the vehicle exits — the exit time. Contains `getParkingDurationHours()`, which computes chargeable hours (minimum one hour). Duration logic resides here because the ticket owns the relevant timestamps.

### `Payment.java`
Generated when a vehicle exits. Auto-assigns a unique ID via `AtomicInteger`. Contains a nested `PaymentStatus` enum (`PENDING`, `COMPLETED`, `FAILED`) providing clear, self-documenting state transitions.

### `CustomExceptions.java`
A container class holding three domain-specific unchecked exceptions:
- `SlotNotAvailableException` — raised when no slot exists for the requested vehicle type
- `InvalidTicketException` — raised when the provided ticket ID does not match any active ticket
- `VehicleAlreadyParkedException` — raised when the same vehicle attempts to park twice
### `IParkingService.java`
The service contract. Defines `park()`, `exit()`, and `getAvailableSlotCount()` as an interface, decoupling the application logic in `Main` from any specific implementation. This is the architectural foundation of the project.

### `ParkingManager.java`
The concrete implementation of `IParkingService`. Manages the list of slots and active tickets. Uses Java Streams for clean, expressive queries. Performs real fee calculation by chaining through the vehicle's type to retrieve the hourly rate.

### `Main.java`
The application entry point and user interface. Holds an `IParkingService` reference — not a `ParkingManager` reference — demonstrating Dependency Inversion. Menu logic runs in a `while` loop. All user input is validated before processing. Work is delegated to clearly named private methods.
 
---

## 🔮 Potential Extensions

This project is structured to be easily extended:

- **Persistence Layer** — Implement a `DatabaseParkingManager` that satisfies `IParkingService`; `Main.java` requires no changes
- **Unit Testing** — Add JUnit 5 test cases; the interface makes mocking straightforward
- **Multi-Level Parking** — Extend `ParkingSlot` with a `floor` field
- **Monthly Pass Support** — Add a `ParkingPass` entity and corresponding validation logic
- **REST API** — Wrap `IParkingService` in a Spring Boot controller layer
- **GUI** — Replace the console menu with a JavaFX front end
---

## 🤝 Contributing

Contributions are welcome. To contribute:

1. Fork the repository
2. Create a feature branch — `git checkout -b feature/your-feature-name`
3. Commit your changes — `git commit -m "Add: brief description"`
4. Push to your branch — `git push origin feature/your-feature-name`
5. Open a Pull Request
   Please ensure your code follows the existing naming conventions and includes appropriate comments.

---

## 📄 License

This project is licensed under the **MIT License**. See the [LICENSE](LICENSE) file for details.
 
---

*Built with precision. Designed for clarity. Written to last.*