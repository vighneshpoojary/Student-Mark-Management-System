package com.example.studentmarks.controller;

import java.util.List;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.studentmarks.dto.StudentMarkDTO;
import com.example.studentmarks.service.MarkService;

@RestController
@RequestMapping("/api/v1/marks")
@CrossOrigin(origins = "*")
public class MarkController {

    private final MarkService markService;

    public MarkController(MarkService markService) {
        this.markService = markService;
    }

    // CREATE: Add one student mark record.
    @PostMapping
    public ResponseEntity<StudentMarkDTO> addMark(@Valid @RequestBody StudentMarkDTO markDTO) {
        StudentMarkDTO savedMark = markService.addMark(markDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedMark);
    }

    // READ: Get all records.
    @GetMapping
    public List<StudentMarkDTO> getAllMarks() {
        return markService.getAllMarks();
    }

    // READ: Get one record using StudentID.
    @GetMapping("/{studentId}")
    public StudentMarkDTO getMarkById(@PathVariable Integer studentId) {
        return markService.getMarkById(studentId);
    }

    // UPDATE: Replace the details of an existing record.
    @PutMapping("/{studentId}")
    public StudentMarkDTO updateMark(
            @PathVariable Integer studentId,
            @Valid @RequestBody StudentMarkDTO markDTO) {
        return markService.updateMark(studentId, markDTO);
    }

    // DELETE: Delete one record. Successful response has no body (204).
    @DeleteMapping("/{studentId}")
    public ResponseEntity<Void> deleteMark(@PathVariable Integer studentId) {
        markService.deleteMark(studentId);
        return ResponseEntity.noContent().build();
    }

    // REPORT: Find students who scored at least minMarks.
    @GetMapping("/reports/threshold")
    public List<StudentMarkDTO> getByThreshold(@RequestParam Integer minMarks) {
        return markService.getMarksByThreshold(minMarks);
    }

    // REPORT: Find records for a subject (case-insensitive).
    @GetMapping("/reports/subject")
    public List<StudentMarkDTO> getBySubject(@RequestParam String subject) {
        return markService.getMarksBySubject(subject);
    }

    // REPORT: Return the top N marks.
    @GetMapping("/reports/top")
    public List<StudentMarkDTO> getTopScorers(@RequestParam Integer limit) {
        return markService.getTopScorers(limit);
    }
}
