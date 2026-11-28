package com.example.studentmarks.entity;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

// This class represents one row in the StudentMarks database table.
@Entity
@Table(name = "StudentMarks")
public class StudentMark {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer studentID;

    @Column(name = "StudentName", nullable = false, length = 100)
    private String studentName;

    @Column(name = "Subject", nullable = false, length = 50)
    private String subject;

    @Column(name = "Marks", nullable = false)
    private Integer marks;

    @Column(name = "ExamDate", nullable = false)
    private LocalDate examDate;

    // JPA needs a no-argument constructor.
    public StudentMark() {
    }

    public StudentMark(String studentName, String subject, Integer marks, LocalDate examDate) {
        this.studentName = studentName;
        this.subject = subject;
        this.marks = marks;
        this.examDate = examDate;
    }

    public Integer getStudentID() {
        return studentID;
    }

    public void setStudentID(Integer studentID) {
        this.studentID = studentID;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public Integer getMarks() {
        return marks;
    }

    public void setMarks(Integer marks) {
        this.marks = marks;
    }

    public LocalDate getExamDate() {
        return examDate;
    }

    public void setExamDate(LocalDate examDate) {
        this.examDate = examDate;
    }
}
