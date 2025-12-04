package com.sep.sep_backend.course;

import com.sep.sep_backend.courseVocabulary.CourseVocabulary;
import jakarta.persistence.*;

import java.util.List;

@Entity
public class Course {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long courseId;

    private String courseName;

    public Course() {}

    public Course(Long courseId, String courseName) {
        this.courseId = courseId;
        this.courseName = courseName;
    }


    @OneToMany(mappedBy = "course")
    private List<CourseVocabulary> courseVocabularies;


    public Long getCourseId() {
        return courseId;
    }

    public String getCourseName() {
        return courseName;
    }
}
