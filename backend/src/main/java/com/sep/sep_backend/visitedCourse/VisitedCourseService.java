package com.sep.sep_backend.visitedCourse;

import com.sep.sep_backend.course.CourseRepository;
import com.sep.sep_backend.user.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VisitedCourseService {
    private final VisitedCourseRepository visitedCourseRepository;
    private final UserRepository userRepository;
    private final CourseRepository courseRepository;

    public VisitedCourseService(VisitedCourseRepository visitedCourseRepository, UserRepository userRepository, CourseRepository courseRepository) {
        this.visitedCourseRepository = visitedCourseRepository;
        this.userRepository = userRepository;
        this.courseRepository = courseRepository;
    }

    // Diese Methode markiert für einen Nutzer, dass er eine Kurs abgeschlossen hat. Dafür nimmt sie eine userID vom Typ Long
    // und auch die courseID, um den Kurs anzupassen.
    public void setCompleted(Long userID, Long courseID, boolean completed) {
        VisitedCourse visitedCourse = visitedCourseRepository
                .findByUser_IdAndCourse_CourseId(userID, courseID)
                .orElseThrow(() -> new RuntimeException(
                        "VisitedCourse nicht gefunden für userID=" + userID + " und courseID=" + courseID));

        visitedCourse.setCompleted(completed);
        visitedCourseRepository.save(visitedCourse);
    }

    public List<VisitedCourse> getCompletedCourse(Long userID) {
        return visitedCourseRepository.findAllByUser_IdAndCompletedTrue(userID);
    }

    public List<VisitedCourse> findAllByUser_IdAndCompletedTrue(Long userID) {
        return visitedCourseRepository.findAllByUser_IdAndCompletedTrue(userID);
    }
}
