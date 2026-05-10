# Coach Routes

A comprehensive desktop application built with Java 21 for managing bus routes and ticket reservations. This project demonstrates the integration of a Swing-based Graphical User Interface, Object Serialization, and Automated Unit Testing via JUnit 5.

## Project Overview
Developed as a final project for my Java studies, this application serves as a complete **CRUD** *(Create, Read, Update, Delete)* system for a transportation company. It features two distinct operation modes:

* **Administrator Mode:** Full control over route creation, listing, and deletion.

* **User Mode:** Search functionality for available routes and an interactive seat reservation system.

The project highlights Event-Driven Programming, Custom Swing Components, and Persistence using Java's built-in serialization mechanism.

## Key Features

* **Interactive Seat Reservation:** A visual seat matrix where users can select multiple seats. Real-time validation prevents double bookings.
* **Dynamic Route Preview:** Custom-drawn GUI components (`RoutePreview`) that provide visual feedback during route creation.
* **Dual-Role Architecture:** Separate workflows for Admins (infrastructure management) and Users (booking flow).
* **Robust Input Validation:** A helper utility (`ValidateString`) ensures data integrity across all forms.
* **Automatic Data Persistence:** Seamless saving and loading of routes and tickets using the SerializeObject interface.

### Gallery

<p align="center">
  <kbd><img src="./images/main_menu.png" width="300" title="Main Menu"></kbd>
  <kbd><img src="./images/route_preview.png" width="300" title="Route Preview"></kbd>
  <kbd><img src="./images/seat_matrix.png" width="300" title="Seat Selection"></kbd>
  <br>
  <em>Screenshots: Main Menu, Route Preview, and Interactive Seat Matrix.</em>
</p>

## Technical Implementation & Design

### Core Technologies

* **Language:** Java 21
* **Build Tool:** Maven 3.8+
* **GUI Framework:** Java Swing
* **Testing:** JUnit 5

### Architectural Overview

The system is built on a well-documented Object-Oriented architecture, as illustrated in the provided UML class diagram. Key design principles include:

* **Separation of Concerns:** A clear architectural split between the **GUI Layer** (managed by `MainFrame` and specialized `JPanel` subclasses) and the **Business Logic Layer** (`Route`, `Ticket`, `RoutesList` and `TicketsList`), ensuring that data processing is independent of the visual representation; thus making the business logic ***fully reusable***.

* **Encapsulation & Data Integrity:** Strict use of private fields and public accessors in domain models. Data validation is centralized in the `ValidateString` utility to prevent corrupted data from entering the system.

* **Modern Event-Driven Programming:** Instead of bulky interface implementations, the project leverages **Java Lambda expressions** for streamlined `ActionListener` definitions. It also utilizes **Event Adapters** (e.g., `WindowAdapter`, `ComponentAdapter`) to handle specific lifecycle events, such as automatic data saving on window closure.

* **Dynamic UI Management:** Implementation of `CardLayout` for seamless state transitions between *Admin* and *User* interfaces, and `GridBagLayout` for responsive, complex component alignment.

* **Persistence via Serialization**: Leveraging the `Serializable` interface and custom `SerializeObject` implementation to handle long-term data storage. The `MainFrame` orchestrates automatic state preservation (`routes.dat`, `tickets.dat`) upon starting/closing the program; thus ensuring user data is never lost between sessions.

### Class Hierarchy (UML)
The project's structure is governed by a strict class hierarchy, ensuring that data flow and component relationships are transparent and scalable.

<p align="center">
  <kbd>
    <img src="./images/uml_class_diagram.png" alt="UML Class Diagram" width="600">
  </kbd>
  <br>
  <em>Figure 1: The combined UML class diagram of the business and GUI logic</em>
</p>

## Installation and Execution

### Prerequisites

To run this application you need **JDK 21** and **Maven 3.8+** installed.

### Build and Test

To compile and build the project and execute the test cases, run the following *Maven* command:

```bash
mvn clean install
```
### Run the Application

You can launch the GUI directly via *Maven:*

```bash
mvn exec:java
```

Or with *Java* using the **.jar** file:

```bash
java -jar target/CoachRoutes-1.0.jar
```

On **Windows**, you can also run the pre-compiled executable directly:

```bash
target/CoachRoutes.exe
```

## Documentation

Full developer documentation — including the *Specification* and *User Manual* — is available in Hungarian:

* [Specification](./docs/specification.pdf) - The initial specification of the project and applied technologies

* [Documentation](./docs/documentation.pdf) - Detailed implementation logic coupled with user manual