package com.sep.sep_backend.exercise;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.sep.sep_backend.course.Course;
import com.sep.sep_backend.course.CourseRepository;
import com.sep.sep_backend.exercise.exerciseTypes.CheckSingleChoiceDTO;
import com.sep.sep_backend.exercise.exerciseTypes.SingleChoiceDTO;
import com.sep.sep_backend.vocabulary.Vocabulary;
import com.sep.sep_backend.vocabulary.VocabularyService;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.sep.sep_backend.vocabulary.VocabularyRepository;
import com.sep.sep_backend.userVocabulary.UserVocabularyService;

import java.util.ArrayList;
import java.util.List;

@Service
public class ExerciseService {

    private final UserVocabularyService userVocabularyService;

    private final ExerciseRepository exerciseRepository;

    private final VocabularyRepository vocabularyRepository;

    private final CourseRepository courseRepository;

    private final VocabularyService vocabularyService;

    @Autowired
    private ObjectMapper objectMapper; // Verwandelt JSON-Strings in Java-Objekte

    public ExerciseService(UserVocabularyService userVocabularyService,
                           ExerciseRepository exerciseRepository,
                           VocabularyRepository vocabularyRepository,
                           CourseRepository courseRepository,
                           VocabularyService vocabularyService
                           ) {

        this.userVocabularyService = userVocabularyService;
        this.exerciseRepository = exerciseRepository;
        this.vocabularyRepository = vocabularyRepository;
        this.courseRepository = courseRepository;
        this.vocabularyService = vocabularyService;
    }

    /**
     * Erstellt anhand eines String(Vokabel) und des Kurses eine SingleChoiceDTO,
     * war nötig um den Initializer übersichtlich zu halten.
     * @param englishWord String
     * @param course Course
     */
    @Transactional
    public void createSingleChoiceExercise(String englishWord, Course course) {
        Vocabulary voc = vocabularyRepository.findByEnglishWord(englishWord);
        if (voc == null) {
            System.out.println("WARNUNG: Vokabel " + englishWord + " fehlt!");
            return;
        }
        List<Vocabulary> list = vocabularyService.loadVocabularyForSingleChoice(voc.getEnglishWord(), voc.getDifficulty(), false);

        List<String> falseAnswers = new ArrayList<>();
        for (Vocabulary v : list) {
            falseAnswers.add(v.getEnglishWord());
        }
        // Hier wird das SingleChoiceDTO erstellt.
        SingleChoiceDTO dto = new SingleChoiceDTO();
        dto.setVocabularyId(voc.getVocabularyId());
        dto.setAnswer(voc.getEnglishWord());
        dto.setQuestion(voc.getGermanWord());
        dto.setFalseAnswers(falseAnswers);

        Exercise exercise = new Exercise();
        exercise.setExerciseContentDTO(dto);
        if (course == null) {
            throw new IllegalArgumentException("Kurs darf nicht null sein!");
        }
        exercise.setCourse(course);

        try {
            exerciseRepository.saveAndFlush(exercise);
            System.out.println("Erfolgreich gespeichert: " + englishWord);
        } catch (Exception e) {
            System.err.println("Fehler beim Speichern von " + englishWord + ": " + e.getMessage());
        }
    }

    /**
     * In dieser Methode werden die Exercises, die vom Typ SingleChoice sind auf die DTO gemappt,
     * damit man sie an das Frontend senden kann.
     * @return List<SingleChoiceDTO>
     */
    public List<SingleChoiceDTO> loadOnlySingleChoiceExercises() {
        Course anfaenger = courseRepository.findByCourseName("Anfängerkurs");
        // 1. Hole alle Exercises vom Typ 'SingleChoice' und die, die mit Anfängerkurs verbunden sind.
        List<Exercise> exercises = exerciseRepository.findByTypeAndCourse("SingleChoice", anfaenger);
        return exercises.stream()
                .map(this::toSingleChoiceDTO)
                .toList();
    }

    /**
     * Da aus der Datenbank nur die Exercises geladen werden können und nicht die ExerciseContents,
     * mappt diese Methode die Exercises vom Typ SingleChoice auf die SingleChoiceDTO um.
     * @param exercise Exercise
     * @return SingleChoiceDto
     */
    public SingleChoiceDTO toSingleChoiceDTO(Exercise exercise) {

        SingleChoiceDTO content =
                objectMapper.convertValue(
                        exercise.getExerciseContentDTO(),
                        SingleChoiceDTO.class
                );

        SingleChoiceDTO dto = new SingleChoiceDTO();
        dto.setExerciseId(exercise.getExerciseID());
        dto.setVocabularyId(content.getVocabularyId());
        dto.setQuestion(content.getQuestion());
        dto.setAnswer(content.getAnswer());
        dto.setFalseAnswers(content.getFalseAnswers());

        return dto;
    }

    /**
     * Diese Methode überprüft die Eingabe des Nutzers aus dem Frontend für die SingleChoiceDTOs.
     * @param dto CheckSingleChoiceDTO
     * @return boolean
     */
    public boolean checkSingleChoiceAnswer(CheckSingleChoiceDTO dto) {
        if (dto.getClicked() == null || dto.getClicked().size() <= dto.getIndex()) {
            return false;
        }

        String selectedAnswer = dto.getClicked().get(dto.getIndex());

        if (selectedAnswer == null || selectedAnswer.isEmpty()) {
            return false;
        }

        Exercise exercise = exerciseRepository
                .findById(dto.getExerciseId())
                .orElseThrow(() -> new EntityNotFoundException("Übung nicht gefunden"));

        SingleChoiceDTO content = objectMapper.convertValue(
                exercise.getExerciseContentDTO(),
                SingleChoiceDTO.class
        );

        if (content.getAnswer().equals(selectedAnswer)) {
            this.userVocabularyService.markVocabularyAsLearned(dto.getUserId(), dto.getVocabularyId());
            return true;
        }
        return false;
    }
}
