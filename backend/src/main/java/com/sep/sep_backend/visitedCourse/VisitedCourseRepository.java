package com.sep.sep_backend.visitedCourse;

import com.sep.sep_backend.course.Course;
import com.sep.sep_backend.user.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

/**
 * Repository-Interface für den Zugriff auf {@link VisitedCourse}-Daten.
 * <p>
 * Dieses Repository ermöglicht Datenbankoperationen (CRUD) für
 * besuchte/abgeschlossene Kurse.
 * Es erweitert {@link JpaRepository} und stellt dadurch bereits
 * Standardmethoden wie
 * {@code save()}, {@code findById()} oder {@code delete()} bereit.
 * </p>
 */
public interface VisitedCourseRepository extends JpaRepository<VisitedCourse, Long> {
    List<VisitedCourse> findByUser(User user);

    Optional<VisitedCourse> findByUserAndCourse(User user, Course course);

    /**
     * Diese Methode sucht einen Eintrag in der Tabelle {@link VisitedCourse},
     * basierend auf der User-ID und der Kurs-ID.
     * <p>
     * Damit kann z. B. geprüft werden, ob ein Benutzer einen bestimmten Kurs
     * bereits besucht
     * oder abgeschlossen hat.
     * </p>
     *
     * @param userId         Long ID des Benutzers
     * @param courseCourseId Long ID des Kurses
     * @return Optional<VisitedCourse> Optional mit gefundenem Eintrag, oder leer
     *         wenn keiner existiert
     */
    Optional<VisitedCourse> findByUser_IdAndCourse_CourseId(Long userId, Long courseCourseId);

    boolean existsByUserAndCourse(User user, Course course);

    void deleteByUserAndCourse(User user, Course course);

    List<VisitedCourse> findAllByUser_IdAndCompletedTrue(Long userId);

}
