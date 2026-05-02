package com.example.student_course_app.service.impl;

import com.example.student_course_app.entity.Course;
import com.example.student_course_app.entity.Student;
import com.example.student_course_app.exception.EmailAlreadyExistsException;
import com.example.student_course_app.exception.ResourceNotFoundException;
import com.example.student_course_app.repository.CourseRepository;
import com.example.student_course_app.repository.StudentRepository;
import com.example.student_course_app.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;

    @Autowired
    public StudentServiceImpl(StudentRepository studentRepository, CourseRepository courseRepository) {
        this.studentRepository = studentRepository;
        this.courseRepository = courseRepository;
    }

    @Override
    public Student createStudent(Student student) {
        if (studentRepository.findByEmail(student.getEmail()).isPresent()) {
            throw new EmailAlreadyExistsException("Email " + student.getEmail() + " is already registered");
        }
        return studentRepository.save(student);
    }

    @Override
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    @Override
    public Student getStudentById(Long id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student with id " + id + " not found"));
    }

    @Override
    public List<Student> findStudentsInCourse(Long courseId) {
        return studentRepository.findStudentsEnrolledInCourse(courseId);
    }

    @Override
    public Student updateStudent(Long id, Student studentDetails) {
        Student existingStudent = getStudentById(id);
        
        if (!existingStudent.getEmail().equals(studentDetails.getEmail())) {
            if (studentRepository.findByEmail(studentDetails.getEmail()).isPresent()) {
                throw new EmailAlreadyExistsException("Email " + studentDetails.getEmail() + " is already registered");
            }
        }

        existingStudent.setName(studentDetails.getName());
        existingStudent.setEmail(studentDetails.getEmail());
        existingStudent.setAge(studentDetails.getAge());
        existingStudent.setDepartment(studentDetails.getDepartment());
        
        return studentRepository.save(existingStudent);
    }

    @Override
    public void registerStudentForCourse(Long studentId, Long courseId) {
        Student student = getStudentById(studentId);
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new ResourceNotFoundException("Course with id " + courseId + " not found"));
        
        student.enrollInCourse(course);
        studentRepository.save(student);
    }
}
