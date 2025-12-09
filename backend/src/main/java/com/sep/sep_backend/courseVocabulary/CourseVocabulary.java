package com.sep.sep_backend.courseVocabulary;

import com.sep.sep_backend.course.Course;
import com.sep.sep_backend.vocabulary.Vocabulary;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class CourseVocabulary {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long courseVocabularyId;

    @ManyToOne
    @JoinColumn(name = "course_id", nullable = false)
    private Course course;

    @ManyToOne
    @JoinColumn(name = "vocabulary_id", nullable = false)
    private Vocabulary vocabulary;


    public CourseVocabulary() {}
}
