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

    @PostMapping
    public ResponseEntity<StudentMarkDTO> addMark(
            @Valid @RequestBody StudentMarkDTO markDTO) {

        StudentMarkDTO savedMark = markService.addMark(markDTO);

        return ResponseEntity.status(HttpStatus.CREATED).body(savedMark);
    }

    @GetMapping
    public List<StudentMarkDTO> getAllMarks() {
        return markService.getAllMarks();
    }

    // The record is retrieved using MarkID.
    @GetMapping("/{markId}")
    public StudentMarkDTO getMarkById(
            @PathVariable Integer markId) {

        return markService.getMarkById(markId);
    }

    @PutMapping("/{markId}")
    public StudentMarkDTO updateMark(
            @PathVariable Integer markId,
            @Valid @RequestBody StudentMarkDTO markDTO) {

        return markService.updateMark(markId, markDTO);
    }

    @DeleteMapping("/{markId}")
    public ResponseEntity<Void> deleteMark(
            @PathVariable Integer markId) {

        markService.deleteMark(markId);

        return ResponseEntity.noContent().build();
    }

    @GetMapping("/reports/threshold")
    public List<StudentMarkDTO> getByThreshold(
            @RequestParam Integer minMarks) {

        return markService.getMarksByThreshold(minMarks);
    }

    @GetMapping("/reports/subject")
    public List<StudentMarkDTO> getBySubject(
            @RequestParam String subject) {

        return markService.getMarksBySubject(subject);
    }

    @GetMapping("/reports/top")
    public List<StudentMarkDTO> getTopScorers(
            @RequestParam Integer limit) {

        return markService.getTopScorers(limit);
    }
}