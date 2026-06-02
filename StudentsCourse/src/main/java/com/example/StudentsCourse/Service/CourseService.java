package com.example.StudentsCourse.Service;

import com.example.StudentsCourse.Model.Course;
import com.example.StudentsCourse.Model.CourseRegistry;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CourseService {

    private List<Course> courses = new ArrayList<>();
    private List<CourseRegistry> enrollments = new ArrayList<>();

    public CourseService() {

        Course c1 = new Course();
        c1.setCourseid("C101");
        c1.setCourseName("Java Full Stack");
        c1.setTrainer("Siva");
        c1.setDurationInWeeks(12);

        Course c2 = new Course();
        c2.setCourseid("C102");
        c2.setCourseName("Python");
        c2.setTrainer("Kumar");
        c2.setDurationInWeeks(10);

        Course c3 = new Course();
        c3.setCourseid("C103");
        c3.setCourseName("PHP");
        c3.setTrainer("Deva");
        c3.setDurationInWeeks(11);

        Course c4 = new Course();
        c4.setCourseid("C104");
        c4.setCourseName("Angular");
        c4.setTrainer("Selvaraj");
        c4.setDurationInWeeks(12);



        courses.add(c1);
        courses.add(c2);
        courses.add(c3);
        courses.add(c4);
    }

    public List<Course> availableCourses() {
        return courses;
    }

    public List<CourseRegistry> EnrolledStudents() {
        return enrollments;
    }

    public void enrollCourse(String name, String emailId, String courseName) {
        enrollments.add(
                new CourseRegistry(name, emailId, courseName)
        );
    }
}