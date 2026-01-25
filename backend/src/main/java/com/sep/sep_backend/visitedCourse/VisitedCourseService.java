package com.sep.sep_backend.visitedCourse;

import com.sep.sep_backend.course.Course;
import com.sep.sep_backend.levelsystem.LevelProgress;
import com.sep.sep_backend.levelsystem.LevelSystemService;
import com.sep.sep_backend.course.CourseRepository;
import com.sep.sep_backend.user.User;
import com.sep.sep_backend.user.UserRepository;
import com.sep.sep_backend.userVocabulary.UserVocabularyRepository;
import com.sep.sep_backend.visitedCourse.dto.VisitedCourseDto;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Service-Klasse zur Verwaltung von besuchten Kursen ({@link VisitedCourse}).
 * <p>
 * Diese Klasse übernimmt die Logik, um Kurs-Fortschritte und abgeschlossene
 * Kurse
 * für Benutzer zu speichern. Zusätzlich wird bei Abschluss eines Kurses
 * (erstmalig)
 * XP vergeben, wodurch sich das Level-System des Users aktualisieren kann.
 * </p>
 */
@Service
@Transactional
public class VisitedCourseService {
        private final VisitedCourseRepository visitedCourseRepository;
        private final CourseRepository courseRepository;
        private final UserRepository userRepository;
        private final UserVocabularyRepository userVocabularyRepository;
        private final LevelSystemService levelSystemService;

        public VisitedCourseService(VisitedCourseRepository visitedCourseRepository,
                        CourseRepository courseRepository,
                        UserRepository userRepository,
                        UserVocabularyRepository userVocabularyRepository,
                        LevelSystemService levelSystemService) {
                this.visitedCourseRepository = visitedCourseRepository;
                this.courseRepository = courseRepository;
                this.userRepository = userRepository;
                this.userVocabularyRepository = userVocabularyRepository;
                this.levelSystemService = levelSystemService;
        }

        public List<VisitedCourseDto> switchCourse(Long userId, Long fromCourseId, Long toCourseId, boolean confirmed) {
                if (fromCourseId.equals(toCourseId)) {
                        throw new IllegalArgumentException("New course cannot be the same as old course.");
                }

                User user = userRepository.findById(userId)
                                .orElseThrow(() -> new EntityNotFoundException("User not found"));

                Course fromCourse = courseRepository.findById(fromCourseId)
                                .orElseThrow(() -> new EntityNotFoundException("Old course not found"));

                VisitedCourse oldVisitedCourse = visitedCourseRepository.findByUserAndCourse(user, fromCourse)
                                .orElseThrow(() -> new EntityNotFoundException("Old course not found in user's list"));

                Course toCourse = courseRepository.findById(toCourseId)
                                .orElseThrow(() -> new EntityNotFoundException("New course not found"));

                if (visitedCourseRepository.existsByUserAndCourse(user, toCourse)) {
                        throw new IllegalStateException("User already has the new course");
                }

                // Check for progress: completed boolean OR learned vocabulary count > 0
                boolean hasProgress = oldVisitedCourse.isCompleted() ||
                                userVocabularyRepository.countLearnedByUserIdAndCourseId(userId, fromCourseId) > 0;

                if (hasProgress && !confirmed) {
                        // Throw exception that Controller will map to 409 or 412
                        throw new IllegalStateException("Confirmation required");
                }

                visitedCourseRepository.deleteByUserAndCourse(user, fromCourse);

                VisitedCourse newVisitedCourse = new VisitedCourse();
                newVisitedCourse.setUser(user);
                newVisitedCourse.setCourse(toCourse);
                newVisitedCourse.setCompleted(false);
                visitedCourseRepository.save(newVisitedCourse);

                return getUserCourses(userId);
        }

        public List<VisitedCourseDto> addCourse(Long userId, Long courseId) {
                User user = userRepository.findById(userId)
                                .orElseThrow(() -> new EntityNotFoundException("User not found"));

                Course course = courseRepository.findById(courseId)
                                .orElseThrow(() -> new EntityNotFoundException("Course not found"));

                if (visitedCourseRepository.existsByUserAndCourse(user, course)) {
                        throw new IllegalStateException("User already has this course");
                }

                VisitedCourse newVisitedCourse = new VisitedCourse();
                newVisitedCourse.setUser(user);
                newVisitedCourse.setCourse(course);
                newVisitedCourse.setCompleted(false);
                visitedCourseRepository.save(newVisitedCourse);

                return getUserCourses(userId);
        }

        public List<VisitedCourseDto> getUserCourses(Long userId) {
                User user = userRepository.findById(userId)
                                .orElseThrow(() -> new EntityNotFoundException("User not found"));

                return visitedCourseRepository.findByUser(user).stream()
                                .map(vc -> new VisitedCourseDto(vc.getCourse().getCourseId(),
                                                vc.getCourse().getCourseName(),
                                                vc.isCompleted()))
                                .collect(Collectors.toList());
        }

        // Diese Methode markiert für einen Nutzer, dass er eine Kurs abgeschlossen hat.
        // Dafür nimmt sie eine userID vom Typ Long
        // und auch die courseID, um den Kurs anzupassen.
        public void setCompleted(Long userID, Long courseID, boolean completed) {
                VisitedCourse visitedCourse = visitedCourseRepository
                                .findByUser_IdAndCourse_CourseId(userID, courseID)
                                .orElseThrow(() -> new RuntimeException(
                                                "VisitedCourse nicht gefunden für userID=" + userID + " und courseID="
                                                                + courseID));

                if (completed && !visitedCourse.isCompleted()) {
                        // XP Logic
                        int xpToAdd = 0;
                        if (courseID == 1) { // Beginner
                                xpToAdd = 50;
                        } else if (courseID == 2) { // Advanced
                                xpToAdd = 100;
                        }

                        if (xpToAdd > 0) {
                                User user = userRepository.findById(userID)
                                                .orElseThrow(() -> new RuntimeException("User not found"));
                                LevelProgress progress = levelSystemService.addXp(user.getLevel(), user.getCurrentXp(),
                                                xpToAdd);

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
                                                "VisitedCourse nicht gefunden für userID=" + userID + " und courseID="
                                                                + courseID));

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
}
