package com.sep.sep_backend.exercise;

import com.sep.sep_backend.course.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ExerciseRepository extends JpaRepository<Exercise, Long> {

    ExerciseContentDTO findByType(String type);

    boolean existsByExerciseContentDTO(ExerciseContentDTO exerciseContentDTO);

    // Findet Exercise anhand des Kurses und des Typen.
    List<Exercise> findByTypeAndCourse(String type, Course course);

    // Methode ünerprüft, ob es einträge mit einer bestimmten KursId gibt
    @Query("""
            SELECT CASE WHEN COUNT(e) > 0 THEN true ELSE false END
                FROM Exercise e
                    WHERE e.course.courseId = :courseID
            """)
    boolean existsByCourseId(@Param("courseID") Long courseID);

    // Findet alle Exercise anhand des Kurses.
    List<Exercise> findByCourse(Course course);
}
