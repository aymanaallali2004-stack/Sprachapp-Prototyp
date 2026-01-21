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
     * @param courseRepository CourseRepository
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
                exerciseService.createSingleChoiceExercise("Banana", courseAnfaenger);
                exerciseService.createSingleChoiceExercise("hot", courseAnfaenger);
                exerciseService.createSingleChoiceExercise("old", courseAnfaenger);
                exerciseService.createSingleChoiceExercise("Water", courseAnfaenger);
                exerciseService.createSingleChoiceExercise("Chair", courseAnfaenger);
                exerciseService.createSingleChoiceExercise("Table", courseAnfaenger);
                exerciseService.createSingleChoiceExercise("Summer", courseAnfaenger);
                exerciseService.createSingleChoiceExercise("Sun", courseAnfaenger);
                exerciseService.createSingleChoiceExercise("House", courseAnfaenger);
                exerciseService.createSingleChoiceExercise("Holiday", courseAnfaenger);
                exerciseService.createSingleChoiceExercise("Food", courseAnfaenger);
                exerciseService.createSingleChoiceExercise("Breakfast", courseAnfaenger);
                exerciseService.createSingleChoiceExercise("is", courseAnfaenger);
                exerciseService.createSingleChoiceExercise("I", courseAnfaenger);
                exerciseService.createSingleChoiceExercise("Boat", courseAnfaenger);
            }

            // Fortgeschrittenenkurs (Advanced Course) - Nur Single Choice mit Medium
            // Vokabeln
            if (!exerciseRepository.existsByCourseId(fortgeschritten.getCourseId())) {
                List<Vocabulary> mediumVocs = vocabularyRepository.findVocabularyByDifficulty("medium");

                for (Vocabulary voc : mediumVocs) {
                    // Erstelle nur Übungen für Einzelwörter (keine Sätze), da
                    // createSingleChoiceExercise darauf ausgelegt ist
                    if (voc.isPhrase()) {
                        exerciseService.createSatzbauExercise(voc.getGermanWord(), voc.getEnglishWord(),
                                fortgeschritten);
                    } else {
                        exerciseService.createSingleChoiceExercise(voc.getEnglishWord(), fortgeschritten);
                    }
                }
            }

            // Hier kommen unter anderem die Aufgaben rein,
            // dazu gehören zum Beispiel die Single-Choice/Multiple-Choice/Freitext-Aufgaben
            // etc...
        };
    }
}
