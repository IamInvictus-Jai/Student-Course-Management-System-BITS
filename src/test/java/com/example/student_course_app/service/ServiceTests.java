package com.example.student_course_app.service;

import com.example.student_course_app.entity.Student;
import com.example.student_course_app.exception.EmailAlreadyExistsException;
import com.example.student_course_app.repository.CourseRepository;
import com.example.student_course_app.repository.StudentRepository;
import com.example.student_course_app.service.impl.StudentServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

public class ServiceTests {

    @Mock
    private StudentRepository studentRepository;

    @Mock
    private CourseRepository courseRepository;

    @InjectMocks
    private StudentServiceImpl studentService;

    @BeforeEach
    public void setup() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    public void testCreateStudentSuccessfully() {
        Student student = new Student("New User", "newuser@example.com", 20, "Engineering");
        when(studentRepository.findByEmail(student.getEmail())).thenReturn(Optional.empty());
        when(studentRepository.save(any(Student.class))).thenReturn(student);

        Student created = studentService.createStudent(student);
        assertThat(created.getName()).isEqualTo("New User");
        verify(studentRepository, times(1)).save(student);
    }

    @Test
    public void testCreateStudentWithDuplicateEmail() {
        Student student = new Student("Duplicate User", "duplicate@example.com", 21, "Science");
        when(studentRepository.findByEmail(student.getEmail())).thenReturn(Optional.of(student));

        assertThatThrownBy(() -> studentService.createStudent(student))
                .isInstanceOf(EmailAlreadyExistsException.class)
                .hasMessageContaining("already registered");
        
        verify(studentRepository, never()).save(any(Student.class));
    }

    @Test
    public void testUpdateStudentDetails() {
        Student existing = new Student("Original Name", "original@example.com", 20, "Arts");
        existing.setId(1L);
        
        Student updatedDetails = new Student("Updated Name", "original@example.com", 22, "Business");
        
        when(studentRepository.findById(1L)).thenReturn(Optional.of(existing));
        when(studentRepository.save(any(Student.class))).thenReturn(existing);

        Student result = studentService.updateStudent(1L, updatedDetails);
        assertThat(result.getName()).isEqualTo("Updated Name");
        assertThat(result.getAge()).isEqualTo(22);
    }
}
