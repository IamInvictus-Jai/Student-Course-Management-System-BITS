package com.example.student_course_app.loader;

import com.example.student_course_app.entity.Course;
import com.example.student_course_app.entity.Student;
import com.example.student_course_app.repository.CourseRepository;
import com.example.student_course_app.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.Arrays;
import java.util.List;

@Component
public class DataLoader implements CommandLineRunner {

    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;

    @Autowired
    public DataLoader(StudentRepository studentRepository, CourseRepository courseRepository) {
        this.studentRepository = studentRepository;
        this.courseRepository = courseRepository;
    }

    @Override
    @Transactional
    public void run(String... args) throws Exception {
        if (studentRepository.count() > 0 || courseRepository.count() > 0) {
            return; // Data already loaded
        }

        // Create Courses
        List<Course> courses = Arrays.asList(
                new Course("Introduction to Java", "CS101", 4, "Fundamentals of Java programming"),
                new Course("Python for Beginners", "CS201", 3, "Introduction to Python"),
                new Course("Database Management Systems", "CS301", 4, "Relational databases and SQL"),
                new Course("Web Application Development", "CS401", 5, "Full-stack web development"),
                new Course("Algorithms and Data Structures", "CS501", 4, "Advanced problem solving"),
                new Course("Calculus and Analysis", "MATH101", 3, "Differential and integral calculus"),
                new Course("Linear Algebra Fundamentals", "MATH201", 3, "Vectors and matrices"),
                new Course("Classical Mechanics", "PHYS101", 4, "Newton's laws and motion"),
                new Course("Organic Chemistry Basics", "CHEM101", 4, "Introduction to organic compounds"),
                new Course("World Literature", "ENG101", 2, "Classic and contemporary works")
        );
        courseRepository.saveAll(courses);

        List<Student> students = Arrays.asList(
                new Student("Michael Chen", "mchen@university.edu", 21, "Computer Science"),
                new Student("Sarah Johnson", "sjohnson@university.edu", 22, "Mathematics"),
                new Student("David Martinez", "dmartinez@university.edu", 20, "Physics"),
                new Student("Emily Davis", "edavis@university.edu", 23, "Computer Science"),
                new Student("James Wilson", "jwilson@university.edu", 19, "Chemistry"),
                new Student("Lisa Anderson", "landerson@university.edu", 21, "Mathematics"),
                new Student("Robert Taylor", "rtaylor@university.edu", 22, "Physics"),
                new Student("Jennifer Lee", "jlee@university.edu", 20, "Biology"),
                new Student("Christopher Moore", "cmoore@university.edu", 24, "Computer Science"),
                new Student("Amanda White", "awhite@university.edu", 23, "History")
        );
        studentRepository.saveAll(students);

        Student michael = studentRepository.findByEmail("mchen@university.edu").get();
        michael.enrollInCourse(courseRepository.findByCode("CS101").get());
        michael.enrollInCourse(courseRepository.findByCode("CS301").get());
        
        Student sarah = studentRepository.findByEmail("sjohnson@university.edu").get();
        sarah.enrollInCourse(courseRepository.findByCode("MATH101").get());
        sarah.enrollInCourse(courseRepository.findByCode("MATH201").get());

        Student david = studentRepository.findByEmail("dmartinez@university.edu").get();
        david.enrollInCourse(courseRepository.findByCode("PHYS101").get());
        
        studentRepository.saveAll(Arrays.asList(michael, sarah, david));
        
        System.out.println("Initial data loaded successfully!");
    }
}
