package com.sep.sep_backend.configuration;

import com.sep.sep_backend.exercise.Exercise;
import com.sep.sep_backend.exercise.ExerciseRepository;
import com.sep.sep_backend.exercise.ExerciseService;
import com.sep.sep_backend.exercise.exerciseTypes.SingleChoiceDTO;
import jakarta.transaction.Transactional;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.DependsOn;
import org.springframework.core.annotation.Order;
import com.sep.sep_backend.course.CourseRepository;
import com.sep.sep_backend.course.Course;
import com.sep.sep_backend.vocabulary.VocabularyRepository;
import com.sep.sep_backend.vocabulary.Vocabulary;
import java.util.List;

@Configuration
public class ExerciseInitializer {

    private final ExerciseService exerciseService;

    public ExerciseInitializer(ExerciseService exerciseService) {
        this.exerciseService = exerciseService;
    }

    /**
     * Erstellt mithilfe von unseren Vokabeln Übungen, die an Kurse gebunden sind.
     * 
     * @param courseRepository   CourseRepository
     * @param exerciseRepository ExerciseRepository
     *
     */
    @Bean
    @Order(3)
    @Transactional
    CommandLineRunner exerciseInit(CourseRepository courseRepository, ExerciseRepository exerciseRepository,
            VocabularyRepository vocabularyRepository) {

        return args -> {
            // Hier werden die Kurse nochmal geladen, damit der Initialisierer weiß, um
            // welche Kurse es sich handelt.
            Course courseAnfaenger = courseRepository.findByCourseName("Anfängerkurs");
            Course fortgeschritten = courseRepository.findByCourseName("Fortgeschrittenenkurs");
            Course experte = courseRepository.findByCourseName("Expertenkurs");

            if (!exerciseRepository.existsByCourseId(courseAnfaenger.getCourseId())) {
                exerciseService.createSingleChoiceExercise("Banana", courseAnfaenger, "English");
                exerciseService.createSingleChoiceExercise("hot", courseAnfaenger, "English");
                exerciseService.createSingleChoiceExercise("old", courseAnfaenger, "English");
                exerciseService.createSingleChoiceExercise("Water", courseAnfaenger, "English");
                exerciseService.createSingleChoiceExercise("Chair", courseAnfaenger, "English");
                exerciseService.createSingleChoiceExercise("Table", courseAnfaenger, "English");
                exerciseService.createSingleChoiceExercise("Summer", courseAnfaenger, "English");
                exerciseService.createSingleChoiceExercise("Sun", courseAnfaenger, "English");
                exerciseService.createSingleChoiceExercise("House", courseAnfaenger, "English");
                exerciseService.createSingleChoiceExercise("Holiday", courseAnfaenger, "English");
                exerciseService.createSingleChoiceExercise("Food", courseAnfaenger, "English");
                exerciseService.createSingleChoiceExercise("Breakfast", courseAnfaenger, "English");
                exerciseService.createSingleChoiceExercise("is", courseAnfaenger, "English");
                exerciseService.createSingleChoiceExercise("I", courseAnfaenger, "English");
                exerciseService.createSingleChoiceExercise("Boat", courseAnfaenger, "English");
            }

            Course courseFranz = courseRepository.findByCourseName("Französisch Anfängerkurs");
            if (courseFranz != null && !exerciseRepository.existsByCourseId(courseFranz.getCourseId())) {
                exerciseService.createSingleChoiceExercise("Banana", courseFranz, "French");
                exerciseService.createSingleChoiceExercise("hot", courseFranz, "French");
                exerciseService.createSingleChoiceExercise("old", courseFranz, "French");
                // ... (truncated common lines if necessary, or just keep them all)
                exerciseService.createSingleChoiceExercise("Water", courseFranz, "French");
                exerciseService.createSingleChoiceExercise("Chair", courseFranz, "French");
                exerciseService.createSingleChoiceExercise("Table", courseFranz, "French");
                exerciseService.createSingleChoiceExercise("Summer", courseFranz, "French");
                exerciseService.createSingleChoiceExercise("Sun", courseFranz, "French");
                exerciseService.createSingleChoiceExercise("House", courseFranz, "French");
                exerciseService.createSingleChoiceExercise("Holiday", courseFranz, "French");
                exerciseService.createSingleChoiceExercise("Food", courseFranz, "French");
                exerciseService.createSingleChoiceExercise("Breakfast", courseFranz, "French");
                exerciseService.createSingleChoiceExercise("is", courseFranz, "French");
                exerciseService.createSingleChoiceExercise("I", courseFranz, "French");
                exerciseService.createSingleChoiceExercise("Boat", courseFranz, "French");
            }

            if (fortgeschritten != null && !exerciseRepository.existsByCourseId(fortgeschritten.getCourseId())) {
                // Satzbau Exercises
                exerciseService.createSatzbauExercise("Ich bin glücklich", "I am happy", fortgeschritten);
                exerciseService.createSatzbauExercise("Das Haus ist groß", "The house is big", fortgeschritten);
                exerciseService.createSatzbauExercise("Wir lernen Deutsch", "We learn German", fortgeschritten);

                // MC Exercises (using known vocabulary)
                exerciseService.createMultipleChoiceExercise("House", true, fortgeschritten);
                exerciseService.createMultipleChoiceExercise("Water", false, fortgeschritten);
                exerciseService.createMultipleChoiceExercise("Summer", true, fortgeschritten);

                // Single Choice for varity
                exerciseService.createSingleChoiceExercise("Holiday", fortgeschritten, "English");
            }

            // Hier kommen unter anderem die Aufgaben rein,
            // dazu gehören zum Beispiel die Single-Choice/Multiple-Choice/Freitext-Aufgaben
            // etc...
        };
    }
}
