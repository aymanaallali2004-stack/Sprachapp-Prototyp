package com.sep.sep_backend.course;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * Service-Klasse zur Verwaltung von Kurs-bezogenen Aktionen.
 * <p>
 * Diese Klasse dient als zentrale Logik-Schicht für Kurs-Funktionen und greift dafür auf
 * das {@link CourseRepository} zu. Zusätzlich wird der {@link com.sep.sep_backend.achievements.AchievementService}
 * verwendet, um Erfolge (Achievements) zu überprüfen, sobald ein Kurs abgeschlossen wurde.
 * </p>
 */
@Service
public class CourseService {

    /**
     * Repository für den Zugriff auf Kurs-Daten in der Datenbank.
     */
    private final CourseRepository courseRepository;

    /**
     * Service zur Verwaltung und Prüfung von Achievements.
     */
    private final com.sep.sep_backend.achievements.AchievementService achievementService;

    /**
     * Konstruktor zum Erzeugen des {@link CourseService}.
     * <p>
     * Spring injiziert hier automatisch die benötigten Abhängigkeiten (Repository und Achievement-Service).
     * </p>
     *
     * @param courseRepository Repository für Kurs-Datenbankzugriffe
     * @param achievementService Service für Achievement-Logik und -Überprüfung
     */
    @Autowired
    public CourseService(CourseRepository courseRepository,
                         com.sep.sep_backend.achievements.AchievementService achievementService) {
        this.courseRepository = courseRepository;
        this.achievementService = achievementService;
    }

    /**
     * Markiert einen Kurs als abgeschlossen und triggert anschließend die Achievement-Überprüfung.
     * <p>
     * Aktuell liegt der Fokus hierbei auf dem Achievement-Teil. Die eigentliche Logik zum Speichern,
     * dass ein Kurs besucht bzw. abgeschlossen wurde (z. B. über ein {@code VisitedCourseRepository}),
     * kann hier später ergänzt werden.
     * </p>
     *
     * @param userId ID des Benutzers, der den Kurs abgeschlossen hat
     * @param courseId ID des abgeschlossenen Kurses
     */
    public void completeCourse(Long userId, Long courseId) {
        // Logic to mark course as visited/completed would go here (e.g.
        // VisitedCourseRepository)
        // For now, we focusing on the achievement part as requested.
        achievementService.checkCourseCompletion(userId);
    }
}
