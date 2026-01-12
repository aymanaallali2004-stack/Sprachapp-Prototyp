package com.sep.sep_backend.configuration;

import com.sep.sep_backend.exercise.Exercise;
import com.sep.sep_backend.exercise.ExerciseContentDTO;
import com.sep.sep_backend.exercise.exerciseTypes.SingleChoiceDTO;
import com.sep.sep_backend.vocabulary.Vocabulary;
import com.sep.sep_backend.vocabulary.VocabularyRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.annotation.Order;
import com.sep.sep_backend.exercise.ExerciseRepository;
import com.sep.sep_backend.exercise.ExerciseService;
import com.sep.sep_backend.course.CourseRepository;
import com.sep.sep_backend.course.Course;

import java.util.ArrayList;
import java.util.List;

@Configuration
@Order(3)
public class ExerciseInitializer {
    @Bean
    CommandLineRunner exerciseInit(ExerciseRepository exerciseRepository,
                                   VocabularyRepository vocabularyRepository,
                                   ExerciseService exerciseService,
                                   CourseRepository courseRepository) {

        return args -> {
            //Hier werden die Kurse nochmal geladen, damit der Initialisierer weiß, um welche Kurse es sich handelt.
            Course courseAnfaenger = new Course();
            Course courseFortgeschritten = new Course();
            Course courseExperte = new Course();

            if(courseRepository.existsByCourseName("Anfängerkurs")) {
                 courseAnfaenger = courseRepository.findByCourseName("Anfängerkurs");
            }
            if(courseRepository.existsByCourseName("Fortgeschrittenenkurs")) {
                 courseFortgeschritten = courseRepository.findByCourseName("Fortgeschrittenenkurs");
            }
            if(courseRepository.existsByCourseName("Expertenkurs")) {
                 courseExperte = courseRepository.findByCourseName("Expertenkurs");
            }

            Vocabulary voc = new Vocabulary();
            List<Vocabulary> list = new ArrayList<Vocabulary>();
            if(vocabularyRepository.existsByEnglishWord("Banana")) {
                System.out.println("Vokabel gefunden");
                voc = vocabularyRepository.findByEnglishWord("Banana");
                list = exerciseService.loadVocabularies(voc.getEnglishWord(), voc.getDifficulty(), false);

                Exercise exercise = new Exercise();

                SingleChoiceDTO singleChoiceDTO = new SingleChoiceDTO();
                singleChoiceDTO.setAnswer(voc.getEnglishWord());
                singleChoiceDTO.setQuestion(voc.getGermanWord());

                // Da die setFalseAnswers eine String Liste beansprucht,
                // musste ich die Liste umkopieren mit den String-Werten.
                List<String> vocabularyList = new ArrayList<String>();
                for (Vocabulary v : list) {
                    vocabularyList.add(v.getEnglishWord());
                }

                singleChoiceDTO.setFalseAnswers(vocabularyList);
                System.out.println("Das sind die falschen Antworten" + singleChoiceDTO.getFalseAnswers());
                exercise.setType("SingleChoice");
                exercise.setExerciseContentDTO(singleChoiceDTO);
                exercise.setCourse(courseAnfaenger);
                exerciseRepository.save(exercise);
            }




            // Hier kommen unter anderem die Aufgaben rein,
            // dazu gehören zum Beispiel die Single-Choice/Multiple-Choice/Freitext-Aufgaben etc...
        };
    }
}
