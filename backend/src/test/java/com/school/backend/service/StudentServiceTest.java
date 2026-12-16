package com.school.backend.service;

import com.school.backend.dto.StudentRequest;
import com.school.backend.entity.Student;
import com.school.backend.exception.DuplicateResourceException;
import com.school.backend.exception.ResourceNotFoundException;
import com.school.backend.repository.StudentRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class StudentServiceTest {

    @Mock
    private StudentRepository studentRepository;

    @InjectMocks
    private StudentService studentService;

    @Test
    void createStudentSucceedsWhenAdmissionNumberUnique() {
        StudentRequest req = new StudentRequest();
        req.setAdmissionNumber("ADM900");
        req.setStudentName("Aarav");
        req.setClassId(1);
        req.setAcademicYear("2026-2027");

        Student saved = new Student();
        saved.setStudentId(10);
        saved.setAdmissionNumber("ADM900");
        saved.setStudentName("Aarav");

        when(studentRepository.existsByAdmissionNumber("ADM900")).thenReturn(false);
        when(studentRepository.save(any(Student.class))).thenReturn(saved);
        when(studentRepository.findById(10)).thenReturn(Optional.of(saved));

        Student result = studentService.createStudent(req);
        assertEquals(10, result.getStudentId());
        assertEquals("ADM900", result.getAdmissionNumber());
    }

    @Test
    void createStudentThrowsDuplicateOnExistingAdmissionNumber() {
        StudentRequest req = new StudentRequest();
        req.setAdmissionNumber("ADM001");
        when(studentRepository.existsByAdmissionNumber("ADM001")).thenReturn(true);

        assertThrows(DuplicateResourceException.class, () -> studentService.createStudent(req));
        verify(studentRepository, never()).save(any());
    }

    @Test
    void getStudentByIdThrowsNotFoundWhenMissing() {
        when(studentRepository.findById(999)).thenReturn(Optional.empty());
        assertThrows(ResourceNotFoundException.class, () -> studentService.getStudentById(999));
    }

    @Test
    void getStudentsUsesSearchWhenProvided() {
        PageRequest pageable = PageRequest.of(0, 10);
        when(studentRepository.findByStudentNameContainingIgnoreCaseOrAdmissionNumberContainingIgnoreCase("Anu", "Anu", pageable))
                .thenReturn(new PageImpl<>(List.of(new Student())));

        Page<Student> page = studentService.getStudents("Anu", pageable);
        assertEquals(1, page.getTotalElements());
    }
}
