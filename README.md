# 🧩 3.1_SOLID_Patterns_Java

[![Java](https://img.shields.io/badge/Java-%23ED8B00.svg?style=for-the-badge&logo=openjdk&logoColor=white)](https://www.oracle.com/java/)
[![IntelliJ IDEA](https://img.shields.io/badge/IntelliJ%20IDEA-000000.svg?style=for-the-badge&logo=intellij-idea&logoColor=white)](https://www.jetbrains.com/idea/)

Software design requires a shift from "just making it work" to creating maintainable and scalable architectures. This project focuses on implementing the **SOLID** principles using a **Ports & Adapters** (Hexagonal) approach to solve common object-oriented design flaws.

---

## 📂 Project Structure

The repository is organized into five core modules, each exploring a specific SOLID principle and its refactoring process:

### 🚀 S: Single Responsibility (SRP)
Separating concerns to ensure a class has only one reason to change.
* **Core Logic:** Decoupling user data from registration processes.
* **Validation System:** Independent `EmailValidator` and `PasswordValidator` utilities.
* **Services:** Dedicated `EmailService` and `UserRegistrationService` to handle specific business flows.

### 🚀 O: Open/Closed (OCP)
Designing systems that are open for extension but closed for modification.
* **Pattern:** Implementation of the **Factory Pattern** for instrument management.
* **Extensibility:** Adding new instruments (Drums, Piano, Guitar) as adapters without modifying the player's core logic.
* **Interface-Driven:** The `InstrumentPlayer` only interacts with the `Instrument` port.

### 🚀 L: Liskov Substitution (LSP)
Ensuring that subclasses can stand in for their parent classes without breaking the system.
* **Refactoring:** Replaced `UnsupportedOperationException` in the `Ghost` class with a **Strategy Pattern**.
* **Defense Logic:** Introducing `ImmuneDefense` vs `NormalDefense` strategies.
* **Substitutability:** Ensuring all `Character` types can call `takeDamage()` safely.

### 🚀 I: Interface Segregation (ISP)
Splitting "fat" interfaces into smaller, client-specific contracts.
* **Capabilities:** Dividing appliance logic into `PowerAction`, `Washer`, and `ClimateControl`.
* **Precision:** Ensuring a `WashingMachine` doesn't have to implement `cool()` or `heat()` methods.
* **Flexibility:** Combining multiple specific interfaces only where necessary.

### 🚀 D: Dependency Inversion (DIP)
Depending on abstractions (Interfaces) rather than concrete implementations.
* **Architecture:** High-level `ServicePerson` depends on the `UserRepository` port.
* **Decoupling:** The `MySql` adapter implements the port, making the database interchangeable.
* **Inversion:** Moving the control from the implementation to the domain interface.

---

## 📊 Architecture & Design Insights

The project follows **Clean Code** best practices and Hexagonal Architecture:

1.  **Ports (Interfaces):** Define the "What" (e.g., `DefenseStrategy`, `Instrument`). Located in the `port` package.
2.  **Adapters (Implementations):** Define the "How" (e.g., `MySql`, `Warrior`, `Piano`). Located in the `adapter` package.
3.  **Domain/Model:** Pure business entities and logic (e.g., `Person`, `User`).
4.  **Refactoring:** Transitioning from rigid inheritance to flexible composition.

---

## 🛠️ Technologies & Tools
* **Language:** **Java** (JDK 17+).
* **IDE:** **IntelliJ IDEA**.
* **Architecture Style:** **Ports & Adapters** (Hexagonal).
* **Version Control:** Git.

---

## 📥 Installation

1.  **Clone the repository:**
    ```bash
    git clone [https://github.com/FedEx8525/3.1-SOLID_Patterns_Java.git](https://github.com/FedEx8525/3.1-SOLID_Patterns_Java.git)
    ```

2.  **Explore the Exercises:**
    * Navigate to the `src` folder.
    * Each principle (S, O, L, I, D) is contained within its own package.
    * Run the `Main.java` in each package to observe the decoupled behavior.

---

## 🤝 Contributions
This is an educational project aimed at mastering SOLID design patterns. Suggestions for further decoupling or applying additional design patterns (like Decorator or Observer) are welcome.

---
*Developed by **Federico Cantore***
