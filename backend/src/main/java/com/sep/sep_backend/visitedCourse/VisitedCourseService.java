package com.sep.sep_backend.visitedCourse;

import com.sep.sep_backend.levelsystem.LevelProgress;
import com.sep.sep_backend.levelsystem.LevelSystemService;
import com.sep.sep_backend.user.User;
import com.sep.sep_backend.user.UserRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class VisitedCourseService {
    private final VisitedCourseRepository visitedCourseRepository;

    private final LevelSystemService levelSystemService;
    private final UserRepository userRepository;

    public VisitedCourseService(VisitedCourseRepository visitedCourseRepository, LevelSystemService levelSystemService,
            UserRepository userRepository) {
        this.visitedCourseRepository = visitedCourseRepository;
        this.levelSystemService = levelSystemService;
        this.userRepository = userRepository;
    }

    // Diese Methode markiert für einen Nutzer, dass er eine Kurs abgeschlossen hat.
    // Dafür nimmt sie eine userID vom Typ Long
    // und auch die courseID, um den Kurs anzupassen.
    public void setCompleted(Long userID, Long courseID, boolean completed) {
        VisitedCourse visitedCourse = visitedCourseRepository
                .findByUser_IdAndCourse_CourseId(userID, courseID)
                .orElseThrow(() -> new RuntimeException(
                        "VisitedCourse nicht gefunden für userID=" + userID + " und courseID=" + courseID));

        if (completed && !visitedCourse.isCompleted()) {
            // XP Logic
            int xpToAdd = 0;
            if (courseID == 1) { // Beginner
                xpToAdd = 50;
            } else if (courseID == 2) { // Advanced
                xpToAdd = 100;
            }

            if (xpToAdd > 0) {
                User user = userRepository.findById(userID).orElseThrow(() -> new RuntimeException("User not found"));
                LevelProgress progress = levelSystemService.addXp(user.getLevel(), user.getCurrentXp(), xpToAdd);

                user.setLevel(progress.newLevel());
                user.setCurrentXp(progress.newCurrentXp());
                userRepository.save(user);
            }
        }

        visitedCourse.setCompleted(completed);
        visitedCourseRepository.save(visitedCourse);
    }

    // Speichert den Fortschritt (Index) eines Nutzers
    public void updateProgress(Long userID, Long courseID, int index) {
        VisitedCourse visitedCourse = visitedCourseRepository
                .findByUser_IdAndCourse_CourseId(userID, courseID)
                .orElseThrow(() -> new RuntimeException(
                        "VisitedCourse nicht gefunden für userID=" + userID + " und courseID=" + courseID));

        visitedCourse.setCurrentIndex(index);
        visitedCourseRepository.save(visitedCourse);
    }

    // Holt den gespeicherten Fortschritt
    public int getProgress(Long userID, Long courseID) {
        return visitedCourseRepository
                .findByUser_IdAndCourse_CourseId(userID, courseID)
                .map(VisitedCourse::getCurrentIndex)
                .orElse(0);
    }

    public List<VisitedCourse> getCompletedCourse(Long userID) {
        return visitedCourseRepository.findAllByUser_IdAndCompletedTrue(userID);
    }

    public List<VisitedCourse> findAllByUser_IdAndCompletedTrue(Long userID) {
        return visitedCourseRepository.findAllByUser_IdAndCompletedTrue(userID);
    }
}
