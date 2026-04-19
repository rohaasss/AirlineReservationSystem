CREATE DATABASE IF NOT EXISTS airline_db;
USE airline_db;

CREATE TABLE IF NOT EXISTS users (
    id            INT AUTO_INCREMENT PRIMARY KEY,
    username      VARCHAR(50)  UNIQUE NOT NULL,
    password_hash VARCHAR(255) NOT NULL,
    role          ENUM('ADMIN','USER') DEFAULT 'USER',
    created_at    TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS passengers (
    id          INT AUTO_INCREMENT PRIMARY KEY,
    name        VARCHAR(100) NOT NULL,
    email       VARCHAR(100) UNIQUE NOT NULL,
    phone       VARCHAR(20),
    passport_no VARCHAR(30) UNIQUE NOT NULL,
    nationality VARCHAR(50)
);

CREATE TABLE IF NOT EXISTS flights (
    id              INT AUTO_INCREMENT PRIMARY KEY,
    flight_no       VARCHAR(10) UNIQUE NOT NULL,
    origin          VARCHAR(50) NOT NULL,
    destination     VARCHAR(50) NOT NULL,
    departure       DATETIME   NOT NULL,
    total_seats     INT        NOT NULL,
    available_seats INT        NOT NULL
);

CREATE TABLE IF NOT EXISTS bookings (
    id           INT AUTO_INCREMENT PRIMARY KEY,
    flight_id    INT NOT NULL,
    passenger_id INT NOT NULL,
    booking_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    status       ENUM('CONFIRMED','CANCELLED') DEFAULT 'CONFIRMED',
    FOREIGN KEY (flight_id)    REFERENCES flights(id),
    FOREIGN KEY (passenger_id) REFERENCES passengers(id)
);


INSERT IGNORE INTO users (username, password_hash, role)
VALUES ('admin',
        '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy',
        'ADMIN');


INSERT IGNORE INTO flights (flight_no, origin, destination, departure, total_seats, available_seats) VALUES
('FG101', 'Bishkek',  'Istanbul',  '2025-07-10 08:00:00', 150, 150),
('FG202', 'Istanbul', 'Dubai',     '2025-07-11 14:30:00', 120, 120),
('FG303', 'Bishkek',  'Moscow',    '2025-07-12 06:45:00',  80,  80),
('FG404', 'Moscow',   'London',    '2025-07-13 10:00:00', 200, 200),
('FG505', 'Dubai',    'New York',  '2025-07-14 22:00:00', 300, 300);


INSERT IGNORE INTO passengers (name, email, phone, passport_no, nationality) VALUES
('Asel Mamatova',    'asel@mail.kg',    '+996700111222', 'KG1234567', 'Kyrgyz'),
('Bakyt Osmonov',    'bakyt@mail.kg',   '+996550222333', 'KG2345678', 'Kyrgyz'),
('Elena Ivanova',    'elena@mail.ru',   '+79161234567',  'RU9876543', 'Russian'),
('John Smith',       'john@mail.com',   '+12125551234',  'US1122334', 'American');

SELECT 'Database setup complete!' AS message;
