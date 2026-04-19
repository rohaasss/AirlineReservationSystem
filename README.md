# Airline Ticket Reservation System

**Student:** Ormonova Rahilya 
**Course:** PL2  
**Tech Stack:** Java 17 · JavaFX 21 · MySQL 8.0 · Maven

---

## Description

A full-featured airline ticket reservation desktop application built with JavaFX GUI and MySQL database. Users can manage flights, passengers, and bookings through a clean graphical interface with role-based authentication.

---

## Objectives

- Implement full CRUD operations for flights, passengers, and bookings
- Demonstrate all three OOP principles: Encapsulation, Inheritance, Polymorphism
- Provide a JavaFX GUI with login, dashboard, and management panels
- Secure the app with username/password authentication and role-based access (ADMIN / USER)
- Support data export to CSV and JSON, and import from CSV
- Store all data persistently in a MySQL relational database

---

## Project Requirements

1. **CRUD Operations** — Create, Read, Update, Delete for Flights, Passengers, Bookings
2. **JavaFX GUI** — Login screen, Dashboard with sidebar, 3 management panels
3. **Input Validation** — Email format, phone format, empty field checks via `InputValidator`
4. **Data Persistence** — MySQL database via JDBC (`DBConnection` Singleton)
5. **Modular Design** — Separated into `model`, `dao`, `service`, `auth`, `ui`, `util` packages
6. **Documentation** — This README with full descriptions and setup instructions
7. **Error Handling** — try-catch in all DAO methods, user-facing status messages in GUI
8. **Encapsulation** — `Person` class with all private fields, public getters/setters
9. **Inheritance** — `Passenger extends Person`, `Admin extends Person`
10. **Polymorphism** — `Exportable` interface implemented differently in `FlightService`, `BookingService`, `PassengerService`

---

## Bonus Features Implemented

- **JavaFX GUI** — Full graphical interface replacing CLI
- **Database Integration** — MySQL with JDBC replaces file-based storage
- **Authentication & Roles** — BCrypt password hashing, ADMIN and USER roles, admin-only UI sections

---

## Project Structure

```
src/main/java/com/airline/
├── App.java                          ← JavaFX entry point
├── model/
│   ├── Person.java                   ← Abstract parent (Encapsulation)
│   ├── Passenger.java                ← extends Person (Inheritance)
│   ├── Admin.java                    ← extends Person (Inheritance)
│   ├── Flight.java
│   └── Booking.java
├── dao/
│   ├── FlightDAO.java                ← SQL CRUD for flights
│   ├── PassengerDAO.java             ← SQL CRUD for passengers
│   ├── BookingDAO.java               ← SQL CRUD for bookings
│   └── UserDAO.java                  ← SQL for user auth
├── service/
│   ├── Exportable.java               ← Interface (Polymorphism)
│   ├── FlightService.java            ← implements Exportable
│   ├── BookingService.java           ← implements Exportable
│   └── PassengerService.java         ← implements Exportable
├── auth/
│   ├── AuthService.java              ← login, register, BCrypt
│   └── SessionManager.java          ← holds current user
├── util/
│   ├── DBConnection.java             ← Singleton JDBC connection
│   └── InputValidator.java          ← validation helpers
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

---

## Setup Instructions

### 1. Install Requirements
- Java JDK 17+
- MySQL Server 8.0 + MySQL Workbench
- IntelliJ IDEA 2024
- Maven (bundled with IntelliJ)

### 2. Set Up the Database
1. Open MySQL Workbench
2. Open `database_setup.sql` (File → Open SQL Script)
3. Execute all (Ctrl+Shift+Enter)

### 3. Configure the Connection
Open `src/main/java/com/airline/util/DBConnection.java`  
Change this line to your MySQL password:
```java
private static final String PASSWORD = "YOUR_MYSQL_PASSWORD";
```

### 4. Run the Application
In IntelliJ IDEA:
- Open the project (File → Open)
- Wait for Maven to download dependencies
- Right-click `App.java` → Run
- Or run via Maven: `mvn javafx:run`

### 5. Default Login
```
Username: admin
Password: admin123
```

---

## OOP Principles Demonstrated

| Principle | Where |
|---|---|
| **Encapsulation** | `Person.java` — all fields private, accessed via getters/setters |
| **Inheritance** | `Passenger extends Person`, `Admin extends Person` |
| **Polymorphism** | `Exportable` interface — each service has its own `exportToCSV()` and `exportToJSON()` |

---

## Export / Import

- Flights: exports to `flights_export.csv` and `flights_export.json`
- Passengers: exports to `passengers_export.csv` and `passengers_export.json`
- Bookings: exports to `bookings_export.csv` and `bookings_export.json`
- Import available for Flights and Passengers from CSV

---

## Presentation Link

https://canva.link/p38mh3a5d5wsc1y

---

## Test Cases

| Action | Input | Expected Output |
|---|---|---|
| Login with wrong password | admin / wrongpass | Error message shown |
| Login with correct credentials | admin / admin123 | Dashboard opens |
| Add flight with empty fields | empty form | Validation error |
| Add flight with valid data | FG999, Bishkek, Dubai, ... | Row appears in table |
| Book a flight | select flight + passenger | Booking confirmed, seat count decreases |
| Cancel booking | select booking row | Status changes to CANCELLED |
| Export CSV | click Export CSV | File created in project root |
