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
            VocabularyService vocabularyService) {

        this.userVocabularyService = userVocabularyService;
        this.exerciseRepository = exerciseRepository;
        this.vocabularyRepository = vocabularyRepository;
        this.courseRepository = courseRepository;
        this.vocabularyService = vocabularyService;
    }

    // Diese Methode nimmt einen String und einen Course entgegen, um dafür eine
    // SingleChoiceExercise zu erstellen.
    @Transactional
    public void createSingleChoiceExercise(String englishWord, Course course, String language) {
        java.util.Optional<Vocabulary> vocOptional = vocabularyRepository.findByEnglishWord(englishWord);
        if (vocOptional.isEmpty()) {
            System.out.println("WARNUNG: Vokabel " + englishWord + " fehlt!");
            return;
        }
        Vocabulary voc = vocOptional.get();
        List<Vocabulary> list = vocabularyService.loadVocabularyForSingleChoice(voc.getEnglishWord(),
                voc.getDifficulty(), false);

        List<String> falseAnswers = new ArrayList<>();
        for (Vocabulary v : list) {
            if ("French".equalsIgnoreCase(language)) {
                String french = v.getFrenchWord();
                // Fallback to English if French word is missing, to avoid nulls
                falseAnswers.add(french != null ? french : v.getEnglishWord());
            } else {
                falseAnswers.add(v.getEnglishWord());
            }
        }
        // Hier wird das SingleChoiceDTO erstellt.
        SingleChoiceDTO dto = new SingleChoiceDTO();
        dto.setVocabularyId(voc.getVocabularyId());

        if ("French".equalsIgnoreCase(language)) {
            String ans = voc.getFrenchWord();
            dto.setAnswer(ans != null ? ans : voc.getEnglishWord());
        } else {
            dto.setAnswer(voc.getEnglishWord());
        }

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

    // Hier werden die eigentlichen SingleChoiceDTOs geladen.
    public List<SingleChoiceDTO> loadOnlySingleChoiceExercises(String courseName) {
        Course course = courseRepository.findByCourseName(courseName);
        if (course == null) {
            return new ArrayList<>();
        }
        // 1. Hole alle Exercises vom Typ 'SingleChoice' und die, die mit dem Kurs
        // verbunden sind.
        List<Exercise> exercises = exerciseRepository.findByTypeAndCourse("SingleChoice", course);
        return exercises.stream()
                .map(this::toSingleChoiceDTO)
                .toList();
    }

    // Methode wird benutzt, um ein korrektes DTO für das Frontend zu bauen.
    public SingleChoiceDTO toSingleChoiceDTO(Exercise exercise) {

        SingleChoiceDTO content = objectMapper.convertValue(
                exercise.getExerciseContentDTO(),
                SingleChoiceDTO.class);

        SingleChoiceDTO dto = new SingleChoiceDTO();
        dto.setExerciseId(exercise.getExerciseID());
        dto.setVocabularyId(content.getVocabularyId());
        dto.setQuestion(content.getQuestion());
        dto.setAnswer(content.getAnswer());
        dto.setFalseAnswers(content.getFalseAnswers());

        return dto;
    }

    // Diese Methode ist dafür da, um die angekreuzte Option aus dem Backend zu
    // überprüfen.
    // Sie nimmt eine SingleChoiceDTO entgegen.
    // Und gibt ein boolean zurück.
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
                SingleChoiceDTO.class);

        if (content.getAnswer().equals(selectedAnswer)) {
            String language = "English";
            if (exercise.getCourse() != null && exercise.getCourse().getCourseName().contains("Französisch")) {
                language = "French";
            }
            this.userVocabularyService.markVocabularyAsLearned(dto.getUserId(), dto.getVocabularyId(), language);
            return true;
        }
        return false;
    }
}
