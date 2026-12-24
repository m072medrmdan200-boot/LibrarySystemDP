# Library Management System

A Java Swing application for managing a small library. Members can borrow and return books, magazines and DVDs, choose loan add-ons, and get notified when a waited-for item is returned.

## Features

- View all library items and their status
- Borrow and return items
- Optional add-ons: extended period, home delivery, insurance
- Waiting list with notifications
- Membership check and a limit of 3 loans per member
- Add new items
- GUI and console demo

## Design Patterns

| Pattern | Where | Why |
|---|---|---|
| Simple Factory | `ItemFactory` | Creates `Book`, `Magazine` or `DVD` in one place |
| Singleton | `LibraryManager` | One shared store for items, members and loans |
| Observer | `LibraryItem`, `ItemObserver`, `Member` | Notifies waiting members when an item is returned |
| Decorator | `Loan`, `BasicLoan`, `LoanDecorator` and its subclasses | Combines loan add-ons at runtime |
| Protection Proxy | `LibraryServiceProxy` | Checks membership and loan limit, and logs requests |

## SOLID Principles

- **Single Responsibility:** `ItemFactory` creates items, `LibraryManager` stores data, and `LibraryServiceProxy` handles access control and logging.
- **Open/Closed:** A new add-on gets its own decorator class without changing the existing decorators. This is partial: `LoanOption` and `RealLibraryService` still need an update.
- **Liskov Substitution:** `Book`, `Magazine` and `DVD` can be used wherever a `LibraryItem` is expected.
- **Interface Segregation:** `ItemObserver` and `LibraryService` are small and focused.
- **Dependency Inversion:** `LibraryItem` depends on the `ItemObserver` interface, not on `Member`.

## Project Structure

```
src/
├── Main.java
├── decorator/
├── factory/
├── gui/
├── model/
├── observer/
├── proxy/
└── singleton/
```

## How to Run

Install a JDK (Java 8 or later) and make sure `java` and `javac` are on your PATH.

From the project folder:

- **Windows:** run `run.bat`.
- **macOS or Linux:** run `sh run.sh`.

Both scripts compile the source and open the Swing interface. To run the console demo after compiling, use `java -cp out Main console`.

You can also compile with Apache Ant using `ant compile`, launch the GUI with `ant run`, or launch the console demo with `ant console`. Ant is optional.
## Possible Improvements

- Save data to a file or database
- Reserve returned items for waiting members
- Stop members from joining the waiting list for an item they already hold
