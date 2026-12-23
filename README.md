# Library System Design Patterns

A Java library management demo with a Swing interface and a console demonstration.

## Design patterns

| Pattern | Implementation |
| --- | --- |
| Singleton | `LibraryManager` maintains the shared library state. |
| Factory | `ItemFactory` creates books, magazines, and DVDs. |
| Decorator | Loan decorators add extended periods, delivery, and insurance. |
| Observer | Waiting members are notified when an item becomes available. |
| Proxy | `LibraryServiceProxy` checks membership and loan limits and logs requests. |

## Requirements

A Java Development Kit (JDK), version 8 or later, with `java` and `javac` on your PATH.

## Run

On Windows, run `run.bat`. On macOS or Linux, run `sh run.sh`.

To compile and run the console demo manually on Windows PowerShell:

```powershell
New-Item -ItemType Directory -Force out
javac -d out (Get-ChildItem src -Recurse -Filter *.java | ForEach-Object FullName)
java -cp out Main console
```

For the graphical interface, run `java -cp out Main` after compiling.

The application starts with sample items and members. Use the interface to borrow and return items, select loan options, add catalog items, and toggle membership status. Changes are kept in memory for the current session.

## Project structure

- `src/factory` — catalog items and their factory
- `src/singleton` — shared library manager
- `src/decorator` — loan options
- `src/observer` — availability notifications
- `src/proxy` — library service and access checks
- `src/model` — member model
- `src/gui` — Swing interface
- `src/Main.java` — application entry point
