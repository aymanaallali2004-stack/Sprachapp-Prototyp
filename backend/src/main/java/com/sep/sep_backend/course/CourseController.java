package com.sep.sep_backend.course;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.CrossOrigin;

import java.util.List;

/**
 * Controller-Klasse für Kurs-bezogene Endpunkte (REST API).
 * <p>
 * Diese Klasse stellt HTTP-Endpunkte zur Verfügung, um Kursdaten abzufragen
 * und um Kurs-Aktionen wie das Abschließen eines Kurses auszuführen.
 * Dabei nutzt der Controller den {@link CourseService}, um die eigentliche Logik
 * auszuführen.
 * </p>
 */
@RestController
@CrossOrigin(origins = "http://localhost:4200")
public class CourseController {

    /**
     * Service-Schicht für die Kurs-Logik.
     */
    private final CourseService courseService;
    private final CourseRepository courseRepository;

    /**
     * Konstruktor zum Erzeugen des {@link CourseController}.
     * <p>
     * Spring injiziert hier automatisch den benötigten {@link CourseService}.
     * </p>
     *
     * @param courseService Service für Kurs-Funktionalitäten
     */
    @Autowired
    public CourseController(CourseService courseService, CourseRepository courseRepository) {
        this.courseService = courseService;
        this.courseRepository = courseRepository;
    }

    /**
     * Gibt eine Liste aller verfügbaren Kurse zurück.
     * <p>
     * Aktuell handelt es sich hier um eine Platzhalter-Implementierung, die eine leere Liste zurückgibt.
     * Normalerweise würde hier z. B. {@code courseRepository.findAll()} über den Service aufgerufen werden.
     * </p>
     *
     * @return List<Course> Liste aller Kurse
     */
    @GetMapping("/courses")
    public List<Course> getCourses() {
        return courseRepository.findAll();
    }

    /**
     * Markiert einen bestimmten Kurs als abgeschlossen für einen bestimmten Benutzer.
     * <p>
     * Über diesen Endpunkt wird die Completion-Logik gestartet, die aktuell vor allem
     * dafür genutzt wird, um Achievements zu prüfen.
     * </p>
     *
     * @param courseId ID des Kurses, der abgeschlossen wurde
     * @param userId ID des Benutzers, der den Kurs abgeschlossen hat
     */
    @PostMapping("/courses/{courseId}/complete/{userId}")
    public void completeCourse(@PathVariable Long courseId, @PathVariable Long userId) {
        courseService.completeCourse(userId, courseId);
    }
}
