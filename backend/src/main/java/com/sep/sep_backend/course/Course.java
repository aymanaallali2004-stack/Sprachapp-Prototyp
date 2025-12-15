package com.sep.sep_backend.course;

import com.sep.sep_backend.courseVocabulary.CourseVocabulary;
import com.sep.sep_backend.visitedCourse.VisitedCourse;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Entity
@Getter
@Setter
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
}
