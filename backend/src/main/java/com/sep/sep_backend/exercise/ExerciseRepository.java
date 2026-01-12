package com.sep.sep_backend.exercise;

import org.springframework.data.jpa.repository.JpaRepository;

public interface ExerciseRepository extends JpaRepository<Exercise, Long> {

    ExerciseContentDTO findByType(String type);

    boolean existsByExerciseContentDTO(ExerciseContentDTO exerciseContentDTO);
}
