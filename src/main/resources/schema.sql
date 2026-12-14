-- Run this script once in MySQL Workbench.
CREATE DATABASE IF NOT EXISTS student_management_db;
USE student_management_db;

CREATE TABLE IF NOT EXISTS students (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    email VARCHAR(255) NOT NULL UNIQUE,
    course VARCHAR(255) NOT NULL,
    age INT NOT NULL,
    phone VARCHAR(50),
    gender VARCHAR(30),
    address VARCHAR(500),
    joining_date DATE NOT NULL,
    status VARCHAR(30) NOT NULL DEFAULT 'ACTIVE',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE INDEX idx_students_name ON students(name);
CREATE INDEX idx_students_course ON students(course);
CREATE INDEX idx_students_status ON students(status);
CREATE INDEX idx_students_joining_date ON students(joining_date);
