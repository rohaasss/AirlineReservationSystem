# Airline Ticket Reservation System

**Student:** Ormonova Rahilya
**Course:** PL2
**Stack:** Java 17, JavaFX 21, MySQL 8.0, Maven

## About the Project

This is a desktop application for managing airline tickets. It lets you add flights, register passengers, and book seats. Every user has a role — an admin can see and manage everything, while a regular user works within their permissions. All data is stored in a MySQL database and stays there between sessions.

## Goals

The main goal was to apply OOP principles in a real working project, not just know their definitions. I wanted to build something that actually works — with a real database, a proper graphical interface, and authentication, rather than just printing text to the console.

## Requirements

1. CRUD operations — create, read, update and delete for flights, passengers and bookings
2. JavaFX graphical interface with a login screen, sidebar navigation and three management panels
3. Input validation — email format, phone number and required field checks before saving
4. Data persistence using MySQL through JDBC, data is not lost when the app is closed
5. Modular structure — code is split into packages: model, dao, service, auth, ui, util
6. Documentation in this file with project description and setup instructions
7. Error handling — try-catch in all database methods, error messages shown in the interface
8. Encapsulation — the `Person` class has all private fields with getters and setters
9. Inheritance — `Passenger` and `Admin` both extend `Person`
10. Polymorphism — the `Exportable` interface is implemented differently in three service classes

## Bonus Features

All three bonus tasks are implemented: JavaFX GUI instead of a command line interface, MySQL database instead of file-based storage, and a login system with ADMIN and USER roles. Passwords are stored as BCrypt hashes and never in plain text.

## Project Structure

```
src/main/java/com/airline/
├── App.java                       entry point, launches JavaFX
├── model/
│   ├── Person.java                abstract parent class (encapsulation)
│   ├── Passenger.java             extends Person (inheritance)
│   ├── Admin.java                 extends Person (inheritance)
│   ├── Flight.java                flight data
│   └── Booking.java               booking data
├── dao/
│   ├── FlightDAO.java             SQL queries for flights
│   ├── PassengerDAO.java          SQL queries for passengers
│   ├── BookingDAO.java            SQL queries for bookings
│   └── UserDAO.java               SQL queries for authentication
├── service/
│   ├── Exportable.java            interface (polymorphism)
│   ├── FlightService.java         flight business logic and export
│   ├── BookingService.java        booking business logic and export
│   └── PassengerService.java      passenger business logic and export
├── auth/
│   ├── AuthService.java           login, register, BCrypt hashing
│   └── SessionManager.java        stores the current logged-in user
├── util/
│   ├── DBConnection.java          MySQL connection using Singleton pattern
│   └── InputValidator.java        input validation helpers
└── ui/controller/
    ├── LoginController.java
    ├── DashboardController.java
    ├── FlightController.java
    ├── PassengerController.java
    └── BookingController.java

src/main/resources/com/airline/ui/
├── fxml/
│   ├── login.fxml
│   ├── dashboard.fxml
│   ├── flights.fxml
│   ├── passengers.fxml
│   └── bookings.fxml
└── css/
    └── styles.css
```

## How to Run

Before the first launch you need to set up the database. Open MySQL Workbench, open the file `database_setup.sql` via File → Open SQL Script and run it with Ctrl+Shift+Enter. This will create the database and insert some sample data.

Then open `DBConnection.java` and put your MySQL password in the `PASSWORD` field. After that open the project in IntelliJ IDEA, wait for Maven to download dependencies, and run `App.java` by right-clicking it and choosing Run.


## OOP Principles

Encapsulation is implemented in the `Person` class — all fields (name, email, phone) are declared as `private`, and they can only be accessed through methods like `getName()` and `setName()`. You cannot access the fields directly from outside the class.

Inheritance is shown through two child classes. `Passenger extends Person` adds passport number and nationality. `Admin extends Person` adds username, password hash and role. The common fields do not need to be written again because they are already in the parent class.

Polymorphism is implemented through the `Exportable` interface with methods `exportToCSV()` and `exportToJSON()`. Three classes implement it in their own way: `FlightService` exports flights, `PassengerService` exports passengers, and `BookingService` exports bookings. Same method name, three different behaviors.

## Export and Import

From each panel you can export data to CSV or JSON using the buttons in the interface. Files are saved in the project folder: `flights_export.csv`, `passengers_export.csv`, `bookings_export.csv` and the same for JSON. CSV import is available for flights and passengers.

## Test Cases

| Action | Input | Expected Result |
|---|---|---|
| Login with wrong password | admin / wrongpass | Error message appears |
| Login with correct credentials | admin / admin123 | Dashboard opens |
| Add flight with empty fields | empty form | Validation error shown |
| Add flight with valid data | FG999, Bishkek, Dubai... | Row appears in the table |
| Book a flight | select flight and passenger | Booking confirmed, available seats decrease |
| Cancel a booking | select a row in the table | Status changes to CANCELLED |
| Export to CSV | click Export CSV | File appears in the project folder |


---

## Presentation Link

https://canva.link/p38mh3a5d5wsc1y

