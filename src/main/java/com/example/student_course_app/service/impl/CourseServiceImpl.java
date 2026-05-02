package com.example.student_course_app.service.impl;

import com.example.student_course_app.entity.Course;
import com.example.student_course_app.exception.CourseCodeAlreadyExistsException;
import com.example.student_course_app.exception.ResourceNotFoundException;
import com.example.student_course_app.repository.CourseRepository;
import com.example.student_course_app.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class CourseServiceImpl implements CourseService {

    private final CourseRepository courseRepository;

    @Autowired
    public CourseServiceImpl(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    @Override
    public Course createCourse(Course course) {
        if (courseRepository.findByCode(course.getCode()).isPresent()) {
            throw new CourseCodeAlreadyExistsException("Course code " + course.getCode() + " is already in use");
        }
        return courseRepository.save(course);
    }

    @Override
    public List<Course> getAllCourses() {
        return courseRepository.findAll();
    }

    @Override
    public Course getCourseById(Long id) {
        return courseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Course with id " + id + " not found"));
    }

    @Override
    public List<Course> findCoursesForStudent(Long studentId) {
        return courseRepository.findCoursesForStudent(studentId);
    }

    @Override
    public Course updateCourse(Long id, Course courseDetails) {
        Course existingCourse = getCourseById(id);

        if (!existingCourse.getCode().equals(courseDetails.getCode())) {
            if (courseRepository.findByCode(courseDetails.getCode()).isPresent()) {
                throw new CourseCodeAlreadyExistsException("Course code " + courseDetails.getCode() + " is already in use");
            }
        }

        existingCourse.setName(courseDetails.getName());
        existingCourse.setCode(courseDetails.getCode());
        existingCourse.setCredits(courseDetails.getCredits());
        existingCourse.setDescription(courseDetails.getDescription());

        return courseRepository.save(existingCourse);
    }
}
