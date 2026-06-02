package com.example.StudentsCourse.Model;


import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class Course {
    @Id
    private String courseid;
    private String courseName;
    private String trainer;
    private int durationInWeeks;
}
