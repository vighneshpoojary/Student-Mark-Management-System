package com.example.studentmarks.service;

import java.util.List;

import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.studentmarks.dto.StudentMarkDTO;
import com.example.studentmarks.entity.StudentMark;
import com.example.studentmarks.repository.MarkRepository;

@Service
@Transactional
public class MarkServiceImpl implements MarkService {

    private final MarkRepository markRepository;

    // Constructor injection: Spring provides the repository automatically.
    public MarkServiceImpl(MarkRepository markRepository) {
        this.markRepository = markRepository;
    }

    @Override
    public StudentMarkDTO addMark(StudentMarkDTO markDTO) {
        StudentMark mark = convertToEntity(markDTO);
        StudentMark savedMark = markRepository.save(mark);
        return convertToDTO(savedMark);
    }

    @Override
    @Transactional(readOnly = true)
    public List<StudentMarkDTO> getAllMarks() {
        return markRepository.findAll()
                .stream()
                .map(this::convertToDTO)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public StudentMarkDTO getMarkById(Integer studentId) {
        StudentMark mark = findMarkOrThrow(studentId);
        return convertToDTO(mark);
    }

    @Override
    public StudentMarkDTO updateMark(Integer studentId, StudentMarkDTO markDTO) {
        StudentMark existingMark = findMarkOrThrow(studentId);

        // Update the existing row; do not create a new StudentID.
        existingMark.setStudentName(markDTO.getStudentName());
        existingMark.setSubject(markDTO.getSubject());
        existingMark.setMarks(markDTO.getMarks());
        existingMark.setExamDate(markDTO.getExamDate());

        return convertToDTO(markRepository.save(existingMark));
    }

    @Override
    public void deleteMark(Integer studentId) {
        StudentMark mark = findMarkOrThrow(studentId);
        markRepository.delete(mark);
    }

    @Override
    @Transactional(readOnly = true)
    public List<StudentMarkDTO> getMarksByThreshold(Integer minMarks) {
        if (minMarks == null || minMarks < 0 || minMarks > 100) {
            throw new IllegalArgumentException("minMarks must be between 0 and 100");
        }

        return markRepository.findByMarksGreaterThanEqual(minMarks)
                .stream()
                .map(this::convertToDTO)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<StudentMarkDTO> getMarksBySubject(String subject) {
        if (subject == null || subject.isBlank()) {
            throw new IllegalArgumentException("Subject cannot be blank");
        }

        return markRepository.findBySubjectIgnoreCase(subject.trim())
                .stream()
                .map(this::convertToDTO)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<StudentMarkDTO> getTopScorers(Integer limit) {
        if (limit == null || limit < 1 || limit > 100) {
            throw new IllegalArgumentException("limit must be between 1 and 100");
        }

        // Page 0 means the first page. 'limit' controls the number of rows.
        return markRepository.findByOrderByMarksDesc(PageRequest.of(0, limit))
                .stream()
                .map(this::convertToDTO)
                .toList();
    }

    private StudentMark findMarkOrThrow(Integer studentId) {
        return markRepository.findById(studentId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Student mark record not found with ID: " + studentId));
    }

    private StudentMark convertToEntity(StudentMarkDTO dto) {
        StudentMark mark = new StudentMark();
        mark.setStudentID(dto.getStudentID());
        mark.setStudentName(dto.getStudentName());
        mark.setSubject(dto.getSubject());
        mark.setMarks(dto.getMarks());
        mark.setExamDate(dto.getExamDate());
        return mark;
    }

    private StudentMarkDTO convertToDTO(StudentMark mark) {
        StudentMarkDTO dto = new StudentMarkDTO();
        dto.setStudentID(mark.getStudentID());
        dto.setStudentName(mark.getStudentName());
        dto.setSubject(mark.getSubject());
        dto.setMarks(mark.getMarks());
        dto.setExamDate(mark.getExamDate());
        return dto;
    }
}
