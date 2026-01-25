package com.sep.sep_backend.visitedCourse.dto;

import lombok.Data;

@Data
public class VisitedCourseDto {
    private Long courseId;
    private String courseName;
    private boolean completed;

    public VisitedCourseDto(Long courseId, String courseName, boolean completed) {
        this.courseId = courseId;
        this.courseName = courseName;
        this.completed = completed;
    }
}
