package com.sep.sep_backend.visitedCourse;

import com.sep.sep_backend.course.CourseRepository;
import com.sep.sep_backend.levelsystem.LevelProgress;
import com.sep.sep_backend.levelsystem.LevelSystemService;
import com.sep.sep_backend.user.User;
import com.sep.sep_backend.user.UserRepository;
import com.sep.sep_backend.userVocabulary.UserVocabularyRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Optional;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

class VisitedCourseServiceTest {

    // Wir simulieren (mocken) die Abhängigkeiten, damit wir keine echte Datenbank
    // benötigen.
    @Mock
    private VisitedCourseRepository visitedCourseRepository;
    @Mock
    private LevelSystemService levelSystemService;
    @Mock
    private UserRepository userRepository;

    private VisitedCourseService visitedCourseService;

    private UserVocabularyRepository userVocabularyRepository;

    private CourseRepository courseRepository;

    // Diese Methode wird vor jedem Test ausgeführt.
    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this); // Initialisiert die @Mock Felder
        // Wir erstellen den Service und übergeben ihm unsere simulierten Abhängigkeiten
        // (Mocks)
        visitedCourseService = new VisitedCourseService(visitedCourseRepository, levelSystemService, userRepository, userVocabularyRepository, courseRepository);
    }

    // Testet, ob der Fortschritt (Index) auf 0 zurückgesetzt wird, wenn der
    // Beginner Kurs (ID 1) abgeschlossen wird.
    @Test
    void testSetCompletedResetsProgressForBeginnerCourse() {
        // 1. Vorbereitung (Arrange)
        Long userId = 1L;
        Long courseId = 1L; // Beginner Course
        VisitedCourse visitedCourse = new VisitedCourse();
        visitedCourse.setCurrentIndex(10);
        visitedCourse.setCompleted(false);

        when(visitedCourseRepository.findByUser_IdAndCourse_CourseId(userId, courseId))
                .thenReturn(Optional.of(visitedCourse));

        User mockUser = new User();
        mockUser.setLevel(1);
        mockUser.setCurrentXp(0);
        when(userRepository.findById(userId)).thenReturn(Optional.of(mockUser));
        when(levelSystemService.addXp(anyInt(), anyInt(), anyInt())).thenReturn(new LevelProgress(1, 50, 100, 0));

        // 2. Ausführung (Act) - Die eigentliche Methode aufrufen
        visitedCourseService.setCompleted(userId, courseId, true);

        // 3. Überprüfung (Assert)
        // Wir prüfen, ob die save() Methode aufgerufen wurde (um sicherzugehen, dass
        // gespeichert wurde)
        verify(visitedCourseRepository).save(visitedCourse);

        // Wir prüfen, ob der Index tatsächlich auf 0 gesetzt wurde
        assert visitedCourse.getCurrentIndex() == 0 : "Progress should be reset to 0 for Beginner Course";
        assert visitedCourse.isCompleted() : "Course should be marked as completed";
    }

    // Testet, dass der Fortschritt für andere Kurse (nicht Beginner) NICHT
    // zurückgesetzt wird.
    @Test
    void testSetCompletedDoesNotResetProgressForOtherCourses() {
        Long userId = 1L;
        Long courseId = 2L; // Advanced Course (ID ungleich 1)
        VisitedCourse visitedCourse = new VisitedCourse();
        visitedCourse.setCurrentIndex(10);
        visitedCourse.setCompleted(false);

        // Mock Verhalten definieren
        when(visitedCourseRepository.findByUser_IdAndCourse_CourseId(userId, courseId))
                .thenReturn(Optional.of(visitedCourse));

        User mockUser = new User();
        mockUser.setLevel(1);
        mockUser.setCurrentXp(0);
        when(userRepository.findById(userId)).thenReturn(Optional.of(mockUser));
        when(levelSystemService.addXp(anyInt(), anyInt(), anyInt())).thenReturn(new LevelProgress(1, 100, 200, 0));

        // Methode aufrufen
        visitedCourseService.setCompleted(userId, courseId, true);

        // Überprüfen
        verify(visitedCourseRepository).save(visitedCourse);
        // Hier erwarten wir, dass der Index bei 10 DLEIBT
        assert visitedCourse.getCurrentIndex() == 10 : "Progress should NOT be reset for other courses";
        assert visitedCourse.isCompleted() : "Course should be marked as completed";
    }
}
