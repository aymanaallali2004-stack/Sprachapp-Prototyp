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

    //Methode ünerprüft, on es einträge gibt mit einem bestimmten Kurs und Typen gibt
    @Query("SELECT e.course.courseId FROM Exercise e WHERE e.course.courseId = :courseID AND e.type = :type")
    boolean existsByCourseIdAndType(@Param("courseID") Long courseID, @Param("type") String type);
}
