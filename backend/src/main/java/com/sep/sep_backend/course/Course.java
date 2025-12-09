package com.sep.sep_backend.course;

import com.sep.sep_backend.courseVocabulary.CourseVocabulary;
import com.sep.sep_backend.visitedCourse.VisitedCourse;
import jakarta.persistence.*;

import java.util.List;

@Entity
public class Course {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long courseId;

    private String courseName;

    public Course() {}

    public Course(String courseName) {
        this.courseName = courseName;
    }


    @OneToMany(mappedBy = "course")
    private List<CourseVocabulary> courseVocabularies;

    @OneToMany(mappedBy = "course")
    private List<VisitedCourse> visitedCourseList;


    public Long getCourseId() {
        return courseId;
    }

    public void setCourseId(long courseId) {
        this.courseId=courseId;
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName=courseName;
    }
}
