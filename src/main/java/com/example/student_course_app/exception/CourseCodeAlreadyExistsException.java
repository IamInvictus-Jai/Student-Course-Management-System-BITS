package com.example.student_course_app.exception;

public class CourseCodeAlreadyExistsException extends RuntimeException {
    public CourseCodeAlreadyExistsException(String message) {
        super(message);
    }
}
