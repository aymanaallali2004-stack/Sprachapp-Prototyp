package com.sep.sep_backend.courseVocabulary;

import com.sep.sep_backend.course.Course;
import com.sep.sep_backend.vocabulary.Vocabulary;
import jakarta.persistence.*;

@Entity
@Table(
        uniqueConstraints = @UniqueConstraint(columnNames = {"course_id", "vocabulary_id"})
    )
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


    public Long getId() { return courseVocabularyId; }

    public void setId(Long courseVocabularyId) {
        this.courseVocabularyId=courseVocabularyId;
    }

    public Course getCourse() {
        return this.course;
    }
    public void setCourse(Course course) {
        this.course=course;
    }
    public Vocabulary getVocabulary() {
        return this.vocabulary;
    }
    public void setVocabulary(Vocabulary vocabulary) {
        this.vocabulary=vocabulary;
    }
}
