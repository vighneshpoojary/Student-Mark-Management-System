package com.example.studentmarks.service;

import java.util.List;

import com.example.studentmarks.dto.StudentMarkDTO;

// Interface: lists the operations that the service provides.
public interface MarkService {

    StudentMarkDTO addMark(StudentMarkDTO markDTO);

    List<StudentMarkDTO> getAllMarks();

    StudentMarkDTO getMarkById(Integer studentId);

    StudentMarkDTO updateMark(Integer studentId, StudentMarkDTO markDTO);

    void deleteMark(Integer studentId);

    List<StudentMarkDTO> getMarksByThreshold(Integer minMarks);

    List<StudentMarkDTO> getMarksBySubject(String subject);

    List<StudentMarkDTO> getTopScorers(Integer limit);
}
