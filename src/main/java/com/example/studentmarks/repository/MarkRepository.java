package com.example.studentmarks.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.example.studentmarks.entity.StudentMark;

public interface MarkRepository extends JpaRepository<StudentMark, Integer> {

    List<StudentMark> findByMarksGreaterThanEqual(Integer minMarks);

    List<StudentMark> findBySubjectIgnoreCase(String subject);

    List<StudentMark> findByOrderByMarksDesc(Pageable pageable);

    // Check whether the same student already has this subject on this date.
    boolean existsByStudentIDAndSubjectIgnoreCaseAndExamDate(
    	    String studentID, String subject, LocalDate examDate);

    	boolean existsByStudentIDAndSubjectIgnoreCaseAndExamDateAndMarkIDNot(
    	    String studentID, String subject, LocalDate examDate, Integer markID);
}