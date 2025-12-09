package com.sep.sep_backend.visitedCourse;

import com.sep.sep_backend.course.Course;
import com.sep.sep_backend.user.User;
import jakarta.persistence.*;

@Entity
public class VisitedCourse {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long visitedCourseId;

    @ManyToOne
    @JoinColumn(name = "userID", nullable = false)
    private User user;

    @ManyToOne
    @JoinColumn(name = "courseID", nullable = false)
    private Course course;


    public VisitedCourse() {}

    public long getVisitedCourseId() { return visitedCourseId; }

    public long getCourse() { return course.getCourseId(); }
    public void setCourse(Course course) { this.course = course; }

    public long getUser() { return user.getId(); }
    public void setUser(User user) { this.user = user; }

}
