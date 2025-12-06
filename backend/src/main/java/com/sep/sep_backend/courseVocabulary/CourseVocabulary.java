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
    private Long id;

    @ManyToOne
    @JoinColumn(name = "course_id", nullable = false)
    private Course course;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private Vocabulary vocabulary;


    public CourseVocabulary() {}


    public Long getId() { return id; }

    public void setId(Long Id) {
        this.id=Id;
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
