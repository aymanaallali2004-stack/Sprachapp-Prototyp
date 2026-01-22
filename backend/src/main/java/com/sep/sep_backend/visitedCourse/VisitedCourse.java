package com.sep.sep_backend.visitedCourse;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.sep.sep_backend.course.Course;
import com.sep.sep_backend.user.User;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(uniqueConstraints = { @UniqueConstraint(columnNames = { "userID", "courseID" }) })
public class VisitedCourse {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long visitedCourseId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnore
    @JoinColumn(name = "userID", nullable = false)
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnore
    @JoinColumn(name = "courseID", nullable = false)
    private Course course;

    private boolean completed;

    private int currentIndex = 0;

    public VisitedCourse() {
    }
}
