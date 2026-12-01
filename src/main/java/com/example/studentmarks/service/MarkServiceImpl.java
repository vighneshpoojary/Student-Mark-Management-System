
package com.example.studentmarks.service;

import java.time.LocalDate;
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

    // Constructor injection.
    public MarkServiceImpl(MarkRepository markRepository) {
        this.markRepository = markRepository;
    }

    // Add a new student mark record.
    @Override
    public StudentMarkDTO addMark(StudentMarkDTO markDTO) {

        validateMarkDTO(markDTO);

        checkDuplicate(
                markDTO.getStudentID(),
                markDTO.getSubject(),
                markDTO.getExamDate()
        );

        StudentMark mark = convertToEntity(markDTO);

        StudentMark savedMark = markRepository.save(mark);

        return convertToDTO(savedMark);
    }

    // Get all student mark records.
    @Override
    @Transactional(readOnly = true)
    public List<StudentMarkDTO> getAllMarks() {

        return markRepository.findAll()
                .stream()
                .map(this::convertToDTO)
                .toList();
    }

    // Get a record using its MarkID.
    @Override
    @Transactional(readOnly = true)
    public StudentMarkDTO getMarkById(Integer markId) {

        StudentMark mark = findMarkOrThrow(markId);

        return convertToDTO(mark);
    }

    // Update an existing student mark record.
    @Override
    public StudentMarkDTO updateMark(
            Integer markId,
            StudentMarkDTO markDTO) {

        validateMarkDTO(markDTO);

        StudentMark existingMark = findMarkOrThrow(markId);

        boolean duplicate =
                markRepository
                .existsByStudentIDAndSubjectIgnoreCaseAndExamDateAndMarkIDNot(
                        markDTO.getStudentID(),
                        markDTO.getSubject().trim(),
                        markDTO.getExamDate(),
                        markId
                );

        if (duplicate) {
            throw new IllegalArgumentException(
                    "A record already exists for this Student ID, Subject and Exam Date."
            );
        }

        existingMark.setStudentID(markDTO.getStudentID().trim());
        existingMark.setStudentName(markDTO.getStudentName().trim());
        existingMark.setSubject(markDTO.getSubject().trim());
        existingMark.setMarks(markDTO.getMarks());
        existingMark.setExamDate(markDTO.getExamDate());

        StudentMark updatedMark = markRepository.save(existingMark);

        return convertToDTO(updatedMark);
    }

    // Delete a record using MarkID.
    @Override
    public void deleteMark(Integer markId) {

        StudentMark mark = findMarkOrThrow(markId);

        markRepository.delete(mark);
    }

    // Get records with marks greater than or equal to minimum marks.
    @Override
    @Transactional(readOnly = true)
    public List<StudentMarkDTO> getMarksByThreshold(Integer minMarks) {

        if (minMarks == null || minMarks < 0 || minMarks > 100) {
            throw new IllegalArgumentException(
                    "Minimum marks must be between 0 and 100."
            );
        }

        return markRepository.findByMarksGreaterThanEqual(minMarks)
                .stream()
                .map(this::convertToDTO)
                .toList();
    }

    // Search records by subject.
    @Override
    @Transactional(readOnly = true)
    public List<StudentMarkDTO> getMarksBySubject(String subject) {

        if (subject == null || subject.isBlank()) {
            throw new IllegalArgumentException(
                    "Subject cannot be blank."
            );
        }

        return markRepository.findBySubjectIgnoreCase(subject.trim())
                .stream()
                .map(this::convertToDTO)
                .toList();
    }

    // Get top scorers.
    @Override
    @Transactional(readOnly = true)
    public List<StudentMarkDTO> getTopScorers(Integer limit) {

        if (limit == null || limit < 1 || limit > 100) {
            throw new IllegalArgumentException(
                    "Top scorers limit must be between 1 and 100."
            );
        }

        return markRepository
                .findByOrderByMarksDesc(PageRequest.of(0, limit))
                .stream()
                .map(this::convertToDTO)
                .toList();
    }

    // Check duplicate StudentID + Subject + ExamDate.
    private void checkDuplicate(
            String studentID,
            String subject,
            LocalDate examDate) {

        boolean duplicate =
                markRepository
                .existsByStudentIDAndSubjectIgnoreCaseAndExamDate(
                        studentID.trim(),
                        subject.trim(),
                        examDate
                );

        if (duplicate) {
            throw new IllegalArgumentException(
                    "A record already exists for this Student ID, Subject and Exam Date."
            );
        }
    }

    // Validate incoming data.
    private void validateMarkDTO(StudentMarkDTO markDTO) {

        if (markDTO == null) {
            throw new IllegalArgumentException(
                    "Student mark data cannot be empty."
            );
        }

        if (markDTO.getStudentID() == null ||
                markDTO.getStudentID().isBlank() ||
                markDTO.getStudentID().trim().length() > 30) {

            throw new IllegalArgumentException(
                    "Student ID is required and must not exceed 30 characters."
            );
        }

        if (markDTO.getStudentName() == null ||
                markDTO.getStudentName().isBlank()) {

            throw new IllegalArgumentException(
                    "Student name cannot be empty."
            );
        }

        if (markDTO.getSubject() == null ||
                markDTO.getSubject().isBlank()) {

            throw new IllegalArgumentException(
                    "Subject cannot be empty."
            );
        }

        if (markDTO.getMarks() == null ||
                markDTO.getMarks() < 0 ||
                markDTO.getMarks() > 100) {

            throw new IllegalArgumentException(
                    "Marks must be between 0 and 100."
            );
        }

        if (markDTO.getExamDate() == null) {
            throw new IllegalArgumentException(
                    "Exam date cannot be empty."
            );
        }
    }

    // Find a record or throw an exception.
    private StudentMark findMarkOrThrow(Integer markId) {

        return markRepository.findById(markId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Student mark record not found with Mark ID: " + markId
                ));
    }

    // Convert DTO into Entity.
    private StudentMark convertToEntity(StudentMarkDTO dto) {

        StudentMark mark = new StudentMark();

        mark.setStudentID(dto.getStudentID().trim());
        mark.setStudentName(dto.getStudentName().trim());
        mark.setSubject(dto.getSubject().trim());
        mark.setMarks(dto.getMarks());
        mark.setExamDate(dto.getExamDate());

        return mark;
    }

    // Convert Entity into DTO.
    private StudentMarkDTO convertToDTO(StudentMark mark) {

        StudentMarkDTO dto = new StudentMarkDTO();

        dto.setMarkID(mark.getMarkID());
        dto.setStudentID(mark.getStudentID());
        dto.setStudentName(mark.getStudentName());
        dto.setSubject(mark.getSubject());
        dto.setMarks(mark.getMarks());
        dto.setExamDate(mark.getExamDate());

        return dto;
    }
}
