-- Run this script in MySQL Workbench.
CREATE DATABASE IF NOT EXISTS student_marks_db;
USE student_marks_db;

-- Spring Boot JPA can create/update this table automatically.
-- This SQL is included so the required schema is easy to understand.
CREATE TABLE IF NOT EXISTS StudentMarks (
    StudentID INT PRIMARY KEY AUTO_INCREMENT,
    StudentName VARCHAR(100) NOT NULL,
    Subject VARCHAR(50) NOT NULL,
    Marks INT NOT NULL,
    ExamDate DATE NOT NULL
);
