# Employee Payroll System (Java)

A simple console-based Java project that models employees and payroll operations using object-oriented programming (OOP) concepts.

## Features

- Represents employees with a shared base type.
- Supports different employee categories (e.g., full-time and part-time).
- Basic payroll management operations:
	- Add an employee
	- Remove an employee by ID
	- Display employee details

## Tech

- Language: Java
- Style: OOP (classes, inheritance, polymorphism)

## Project Structure

- `Main.java` — Entry point for running the program.
- `Employee.java` — Base employee model.
- `FullTime.java` — Full-time employee implementation.
- `PartTime.java` — Part-time employee implementation.
- `PayRoll.java` — Payroll manager (stores employee list and basic operations).

## Getting Started

### Prerequisites

- Java JDK 8+ installed
- A terminal (or VS Code)

### Compile

From the project root:

```bash
javac *.java
```

### Run

```bash
java Main
```

## Usage

Run the program using the steps above. The `Main` class demonstrates how employees are created and managed through the `PayRoll` class.

## Notes / Limitations

- This is an in-memory, console-based example (no database or file persistence).
- `PayRoll.removeEmp(int id)` removes by ID; if the ID is not found, nothing is removed.

## Possible Improvements

- Add input validation and user-friendly CLI menus.
- Add persistence (CSV/JSON/database).
- Add search/list functions (e.g., list all employees, find by ID).
- Add unit tests.

## License

See `LICENSE`.