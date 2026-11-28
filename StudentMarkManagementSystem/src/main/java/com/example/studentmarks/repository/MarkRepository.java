package com.example.studentmarks.repository;

import java.util.List;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.example.studentmarks.entity.StudentMark;

// JpaRepository provides save, findAll, findById, deleteById and more.
public interface MarkRepository extends JpaRepository<StudentMark, Integer> {

    // Return records with marks greater than or equal to the given value.
    List<StudentMark> findByMarksGreaterThanEqual(Integer minMarks);

    // Find a subject without considering uppercase/lowercase differences.
    List<StudentMark> findBySubjectIgnoreCase(String subject);

    /*
     * Dynamic Top-N query:
     * Pageable decides how many rows to return.
     * Example: PageRequest.of(0, 5) returns the top 5 records.
     *
     * "TopN" is not a valid dynamic method-name expression in Spring Data.
     */
    List<StudentMark> findByOrderByMarksDesc(Pageable pageable);
}
