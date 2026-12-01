package com.example.studentmarks.entity;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;

@Entity
@Table(
    name = "StudentMarks",
    uniqueConstraints = {
        @UniqueConstraint(
            name = "uk_student_subject_exam_date",
            columnNames = {"StudentID", "Subject", "ExamDate"}
        )
    }
)
public class StudentMark {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "MarkID")
    private Integer markID;

    @Column(name = "studentid", nullable = false, length = 30)
    private String studentID;

    @Column(name = "StudentName", nullable = false, length = 100)
    private String studentName;

    @Column(name = "Subject", nullable = false, length = 50)
    private String subject;

    @Column(name = "Marks", nullable = false)
    private Integer marks;

    @Column(name = "ExamDate", nullable = false)
    private LocalDate examDate;

    public StudentMark() {
    }

    public Integer getMarkID() {
        return markID;
    }

    public void setMarkID(Integer markID) {
        this.markID = markID;
    }

    public String getStudentID() {
        return studentID;
    }

    public void setStudentID(String studentID) {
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