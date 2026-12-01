package com.example.studentmarks.service;

import java.util.List;

import com.example.studentmarks.dto.StudentMarkDTO;

public interface MarkService {

    StudentMarkDTO addMark(StudentMarkDTO markDTO);

    List<StudentMarkDTO> getAllMarks();

    StudentMarkDTO getMarkById(Integer markId);

    StudentMarkDTO updateMark(Integer markId, StudentMarkDTO markDTO);

    void deleteMark(Integer markId);

    List<StudentMarkDTO> getMarksByThreshold(Integer minMarks);

    List<StudentMarkDTO> getMarksBySubject(String subject);

    List<StudentMarkDTO> getTopScorers(Integer limit);
}