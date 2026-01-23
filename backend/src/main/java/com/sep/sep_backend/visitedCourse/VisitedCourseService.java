package com.sep.sep_backend.visitedCourse;

import com.sep.sep_backend.levelsystem.LevelProgress;
import com.sep.sep_backend.levelsystem.LevelSystemService;
import com.sep.sep_backend.user.User;
import com.sep.sep_backend.user.UserRepository;
import org.springframework.stereotype.Service;
import java.util.List;

/**
 * Service-Klasse zur Verwaltung von besuchten Kursen ({@link VisitedCourse}).
 * <p>
 * Diese Klasse übernimmt die Logik, um Kurs-Fortschritte und abgeschlossene Kurse
 * für Benutzer zu speichern. Zusätzlich wird bei Abschluss eines Kurses (erstmalig)
 * XP vergeben, wodurch sich das Level-System des Users aktualisieren kann.
 * </p>
 */
@Service
public class VisitedCourseService {

    /**
     * Repository für Datenbankzugriffe auf {@link VisitedCourse}-Einträge.
     */
    private final VisitedCourseRepository visitedCourseRepository;

    /**
     * Service zur Berechnung und Aktualisierung von XP und Level-Fortschritt.
     */
    private final LevelSystemService levelSystemService;

    /**
     * Repository für Datenbankzugriffe auf {@link User}-Daten.
     */
    private final UserRepository userRepository;

    /**
     * Konstruktor zum Erzeugen des {@link VisitedCourseService}.
     *
     * @param visitedCourseRepository Repository für VisitedCourse-Datenbankoperationen
     * @param levelSystemService Service für XP- und Level-Berechnungen
     * @param userRepository Repository für User-Datenbankoperationen
     */
    public VisitedCourseService(VisitedCourseRepository visitedCourseRepository, LevelSystemService levelSystemService,
                                UserRepository userRepository) {
        this.visitedCourseRepository = visitedCourseRepository;
        this.levelSystemService = levelSystemService;
        this.userRepository = userRepository;
    }

    /**
     * Markiert einen Kurs für einen bestimmten Nutzer als abgeschlossen oder nicht abgeschlossen.
     * <p>
     * Wenn der Kurs auf {@code completed=true} gesetzt wird und der Kurs vorher noch nicht
     * abgeschlossen war, wird zusätzlich XP vergeben. Die XP hängen vom Kurs ab:
     * <ul>
     *   <li>Kurs ID 1 (Beginner): +50 XP</li>
     *   <li>Kurs ID 2 (Advanced): +100 XP</li>
     * </ul>
     * Danach wird der User aktualisiert und gespeichert.
     * </p>
     *
     * @param userID ID des Benutzers
     * @param courseID ID des Kurses
     * @param completed true = Kurs abgeschlossen, false = nicht abgeschlossen
     */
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

    /**
     * Speichert den Fortschritt (Index) eines Nutzers in einem bestimmten Kurs.
     * <p>
     * Der Index kann z. B. dafür genutzt werden, um zu speichern, bei welcher Aufgabe oder Lektion
     * der User zuletzt war.
     * </p>
     *
     * @param userID ID des Benutzers
     * @param courseID ID des Kurses
     * @param index aktueller Fortschrittsindex, der gespeichert werden soll
     */
    public void updateProgress(Long userID, Long courseID, int index) {
        VisitedCourse visitedCourse = visitedCourseRepository
                .findByUser_IdAndCourse_CourseId(userID, courseID)
                .orElseThrow(() -> new RuntimeException(
                        "VisitedCourse nicht gefunden für userID=" + userID + " und courseID=" + courseID));

        visitedCourse.setCurrentIndex(index);
        visitedCourseRepository.save(visitedCourse);
    }

    /**
     * Holt den gespeicherten Fortschritt (Index) eines Nutzers für einen bestimmten Kurs.
     * <p>
     * Falls kein Eintrag existiert, wird standardmäßig {@code 0} zurückgegeben.
     * </p>
     *
     * @param userID ID des Benutzers
     * @param courseID ID des Kurses
     * @return int gespeicherter Fortschrittsindex (oder 0 wenn nicht vorhanden)
     */
    public int getProgress(Long userID, Long courseID) {
        return visitedCourseRepository
                .findByUser_IdAndCourse_CourseId(userID, courseID)
                .map(VisitedCourse::getCurrentIndex)
                .orElse(0);
    }

    /**
     * Gibt alle abgeschlossenen Kurse eines bestimmten Nutzers zurück.
     * <p>
     * Es werden nur {@link VisitedCourse}-Einträge zurückgegeben, bei denen {@code completed=true} ist.
     * Diese Methode kann z. B. genutzt werden, um auf der Startseite abgeschlossene Kurse anzuzeigen.
     * </p>
     *
     * @param userID ID des Benutzers
     * @return List<VisitedCourse> Liste der abgeschlossenen Kurse
     */
    public List<VisitedCourse> getCompletedCourse(Long userID) {
        return visitedCourseRepository.findAllByUser_IdAndCompletedTrue(userID);
    }

    /**
     * Gibt alle abgeschlossenen Kurse eines bestimmten Nutzers zurück.
     * <p>
     * Funktional entspricht diese Methode der {@link #getCompletedCourse(Long)} Methode.
     * Sie ruft das Repository auf und filtert nach allen Einträgen,
     * die {@code completed=true} besitzen.
     * </p>
     *
     * @param userID ID des Benutzers
     * @return List<VisitedCourse> Liste der abgeschlossenen Kurse
     */
    public List<VisitedCourse> findAllByUser_IdAndCompletedTrue(Long userID) {
        return visitedCourseRepository.findAllByUser_IdAndCompletedTrue(userID);
    }
}
