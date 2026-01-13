package com.sep.sep_backend.exercise;

import com.sep.sep_backend.course.Course;
import com.sep.sep_backend.course.CourseRepository;
import com.sep.sep_backend.exercise.exerciseTypes.SingleChoiceDTO;
import com.sep.sep_backend.vocabulary.Vocabulary;
import com.sep.sep_backend.vocabulary.VocabularyService;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import com.sep.sep_backend.vocabulary.VocabularyRepository;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

@Service
public class ExerciseService {

    private final ExerciseRepository exerciseRepository;
    private final VocabularyRepository vocabularyRepository;

    private final CourseRepository courseRepository;

    private final VocabularyService vocabularyService;

    public ExerciseService(ExerciseRepository exerciseRepository,
                           VocabularyRepository vocabularyRepository, CourseRepository courseRepository, VocabularyService vocabularyService) {
        this.exerciseRepository = exerciseRepository;
        this.vocabularyRepository = vocabularyRepository;
        this.courseRepository = courseRepository;
        this.vocabularyService = vocabularyService;
    }

    @Transactional
    public void createSingleChoiceExercise(String englishWord, Course course){
        if (vocabularyRepository.existsByEnglishWord(englishWord)) {
            Vocabulary voc = vocabularyRepository.findByEnglishWord(englishWord);
            List<Vocabulary> list = vocabularyService.loadVocabularies(voc.getEnglishWord(), voc.getDifficulty(), false);

            SingleChoiceDTO dto = new SingleChoiceDTO();
            dto.setAnswer(voc.getEnglishWord());
            dto.setQuestion(voc.getGermanWord());

            List<String> falseAnswers = new ArrayList<>();
            for (Vocabulary v : list) {
                falseAnswers.add(v.getEnglishWord());
            }
            dto.setFalseAnswers(falseAnswers);

            Exercise exercise = new Exercise();
            exercise.setType("SingleChoice");
            exercise.setExerciseContentDTO(dto);
            exercise.setCourse(course);

            // Speichern nur, wenn diese spezifische Übung noch nicht existiert
            exerciseRepository.saveAndFlush(exercise);
            System.out.println("Exercise für " + englishWord + " erstellt.");
        } else {
            System.out.println("WARNUNG: Vokabel " + englishWord + " fehlt in der DB!");
        }
    }

    public List<SingleChoiceDTO> loadOnlySingleChoiceExercises() {
        Course anfaenger = courseRepository.findByCourseName("Anfängerkurse");
        List<SingleChoiceDTO> list = exerciseRepository.findByTypeAndCourse("SingleChoice", anfaenger);
        return list;
    }
}
