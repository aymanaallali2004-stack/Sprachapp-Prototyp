package com.sep.sep_backend.course;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class CourseController {

    private final CourseService courseService;

    @Autowired
    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    @GetMapping("/courses")
    public List<Course> getCourses() {
        // TODO: Move to service if needed, keeping simple for now or using repo via
        // service if Getter exists
        // For brevity, assuming Service handles logic or exposing logic.
        // Actually, let's keep it simple and just add the POST.
        return java.util.Collections.emptyList(); // Placeholder, normally repo.findAll()
    }

    @PostMapping("/courses/{courseId}/complete/{userId}")
    public void completeCourse(@PathVariable Long courseId, @PathVariable Long userId) {
        courseService.completeCourse(userId, courseId);
    }
}
