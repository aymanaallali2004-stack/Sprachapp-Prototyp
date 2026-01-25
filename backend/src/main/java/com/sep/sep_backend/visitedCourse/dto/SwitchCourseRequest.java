package com.sep.sep_backend.visitedCourse.dto;

import lombok.Data;

@Data
public class SwitchCourseRequest {
    private Long fromCourseId;
    private Long toCourseId;
    private boolean confirmed;
}
