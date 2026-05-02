package com.example.student_course_app.repository;

import com.example.student_course_app.entity.Course;
import com.example.student_course_app.entity.Student;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
public class RepositoryTests {

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private CourseRepository courseRepository;

    @Test
    public void testFindStudentsEnrolledInCourse() {
        Course course = new Course("Sample Course", "SC101", 3, "Test description");
        course = courseRepository.save(course);

        Student student = new Student("Test User", "testuser@example.com", 20, "Engineering");
        student.enrollInCourse(course);
        studentRepository.save(student);

        List<Student> enrolledStudents = studentRepository.findStudentsEnrolledInCourse(course.getId());
        assertThat(enrolledStudents).hasSize(1);
        assertThat(enrolledStudents.get(0).getName()).isEqualTo("Test User");
    }

    @Test
    public void testFindStudentByEmail() {
        Student student = new Student("Email Test", "emailtest@example.com", 21, "Science");
        studentRepository.save(student);

        Optional<Student> result = studentRepository.findByEmail("emailtest@example.com");
        assertThat(result).isPresent();
        assertThat(result.get().getName()).isEqualTo("Email Test");
    }

    @Test
    public void testFindCoursesForStudent() {
        Student student = new Student("Course Test Student", "coursetest@example.com", 22, "Arts");
        student = studentRepository.save(student);

        Course course = new Course("Test Course", "TC101", 4, "Test content");
        student.enrollInCourse(course);
        studentRepository.save(student);

        List<Course> studentCourses = courseRepository.findCoursesForStudent(student.getId());
        assertThat(studentCourses).hasSize(1);
        assertThat(studentCourses.get(0).getCode()).isEqualTo("TC101");
    }
}
