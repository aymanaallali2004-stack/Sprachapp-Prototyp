package com.sep.sep_backend.course;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CourseService {

    private final CourseRepository courseRepository;
    private final com.sep.sep_backend.achievements.AchievementService achievementService;

    @Autowired
    public CourseService(CourseRepository courseRepository,
            com.sep.sep_backend.achievements.AchievementService achievementService) {
        this.courseRepository = courseRepository;
        this.achievementService = achievementService;
    }

    public void completeCourse(Long userId, Long courseId) {
        // Logic to mark course as visited/completed would go here (e.g.
        // VisitedCourseRepository)
        // For now, we focusing on the achievement part as requested.
        achievementService.checkCourseCompletion(userId);
    }
}
