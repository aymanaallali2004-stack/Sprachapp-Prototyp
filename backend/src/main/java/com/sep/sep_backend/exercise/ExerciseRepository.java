package com.sep.sep_backend.exercise;

import com.sep.sep_backend.course.Course;
import com.sep.sep_backend.exercise.exerciseTypes.SingleChoiceDTO;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ExerciseRepository extends JpaRepository<Exercise, Long> {

    ExerciseContentDTO findByType(String type);

    boolean existsByExerciseContentDTO(ExerciseContentDTO exerciseContentDTO);

    // Findet Exercise anhand des Kurses und des Typen.
    List<SingleChoiceDTO> findByTypeAndCourse(String type, Course course);
}
