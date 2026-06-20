CREATE DATABASE IF NOT EXISTS sinav_oturma;
USE sinav_oturma;

CREATE TABLE IF NOT EXISTS users (
                                     id INT AUTO_INCREMENT PRIMARY KEY,
                                     username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(100) NOT NULL,
    role VARCHAR(20)
    );

CREATE TABLE IF NOT EXISTS students (
                                        id INT AUTO_INCREMENT PRIMARY KEY,
                                        student_no VARCHAR(20) NOT NULL UNIQUE,
    name VARCHAR(100) NOT NULL,
    surname VARCHAR(100) NOT NULL,
    department VARCHAR(100)
    );

CREATE TABLE IF NOT EXISTS classrooms (
                                          id INT AUTO_INCREMENT PRIMARY KEY,
                                          room_name VARCHAR(50) NOT NULL,
    capacity INT NOT NULL
    );

CREATE TABLE IF NOT EXISTS seating (
                                       id INT AUTO_INCREMENT PRIMARY KEY,
                                       student_id INT,
                                       classroom_id INT,
                                       seat_no INT,
                                       FOREIGN KEY (student_id) REFERENCES students(id),
    FOREIGN KEY (classroom_id) REFERENCES classrooms(id)
    );

INSERT IGNORE INTO users(username, password, role)
VALUES('admin', '1234', 'ADMIN');