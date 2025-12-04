package com.sep.sep_backend.courseVocabulary;

import com.sep.sep_backend.course.Course;
import jakarta.persistence.*;

@Entity
public class CourseVocabulary {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "course_id", nullable = false)
    private Course course;
}
