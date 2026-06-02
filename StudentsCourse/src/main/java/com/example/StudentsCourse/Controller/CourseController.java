package com.example.StudentsCourse.Controller;


import com.example.StudentsCourse.Model.Course;
import com.example.StudentsCourse.Model.CourseRegistry;
import com.example.StudentsCourse.Service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://127.0.0.1:5500")
public class CourseController {
@Autowired
    CourseService courseService;
@GetMapping("/Courses")
    public List<Course> availableCourses(){
    return courseService.availableCourses();

    }
    @GetMapping("/Courses/Enrolled")
    public List<CourseRegistry>EnrolledStudents(){
    return courseService.EnrolledStudents();
    }

    @PostMapping("/Courses/Register")
    public String enrollCourse(@RequestParam("name")String name,
                               @RequestParam("emailId")String emailid,
                               @RequestParam("courseName")String courseName){
    courseService.enrollCourse(name,emailid,courseName);
    return "congratulations" + name + "Enrollment Successful for" +  courseName;
    }

}
