package com.sep.sep_backend.exercise;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.sep.sep_backend.course.Course;
import com.sep.sep_backend.course.CourseRepository;
import com.sep.sep_backend.exercise.exerciseTypes.CheckSingleChoiceDTO;
import com.sep.sep_backend.exercise.exerciseTypes.FreitextDTO;
import com.sep.sep_backend.exercise.exerciseTypes.MultipleChoiceDTO;
import com.sep.sep_backend.exercise.exerciseTypes.SatzbauDTO;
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

    /**
     * Erstellt anhand eines String(Vokabel) und des Kurses eine SingleChoiceDTO,
     * war nötig um den Initializer übersichtlich zu halten.
     * 
     * @param englishWord String
     * @param course      Course
     */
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

    /**
     * In dieser Methode werden die Exercises, die vom Typ SingleChoice sind auf die
     * DTO gemappt,
     * damit man sie an das Frontend senden kann.
     * 
     * @return List<SingleChoiceDTO>
     */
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

    /**
     * Diese Methode lädt alle Aufgaben, die dem Typen Fortgeschrittenenkurs
     * angehören.
     * 
     * @return List<ExerciseContentDTO>
     */
    public List<ExerciseContentDTO> loadAdvancedCourseExercises() {
        Course fortgeschritten = courseRepository.findByCourseName("Fortgeschrittenenkurs");
        List<Exercise> exercises = exerciseRepository.findByCourse(fortgeschritten);

        return exercises.stream()
                .map(exercise -> {
                    ExerciseContentDTO content = exercise.getExerciseContentDTO();

                    // Setze die ExerciseID für alle DTOs
                    if (content instanceof SingleChoiceDTO dto) {
                        dto.setExerciseId(exercise.getExerciseID());
                    } else if (content instanceof FreitextDTO dto) {
                        dto.setExerciseId(exercise.getExerciseID());
                    } else if (content instanceof SatzbauDTO dto) {
                        dto.setExerciseId(exercise.getExerciseID());
                    }

                    return content;
                })
                .toList();
    }

    /**
     * Da aus der Datenbank nur die Exercises geladen werden können und nicht die
     * ExerciseContents,
     * mappt diese Methode die Exercises vom Typ SingleChoice auf die
     * SingleChoiceDTO um.
     * 
     * @param exercise Exercise
     * @return SingleChoiceDto
     */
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

    /**
     * Diese Methode überprüft die Eingabe des Nutzers aus dem Frontend für die
     * SingleChoiceDTOs.
     * 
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

    /**
     * Diese Methode nimmt einen String für das Wort und einen anderen String für
     * den Hinweis,
     * sowie ein Kurs-Objekt, um eine Freitext-Aufgabe zu erstellen.
     * 
     * @param englishWord String
     * @param hint        String
     * @param course      Course
     */
    @Transactional
    public void createFreitextExercise(String englishWord, String hint, Course course) {
        java.util.Optional<Vocabulary> vocOptional = vocabularyRepository.findByEnglishWord(englishWord);
        if (vocOptional.isEmpty()) {
            System.out.println("WARNUNG: Vokabel " + englishWord + " fehlt!");
            return;
        }
        Vocabulary voc = vocOptional.get();

        FreitextDTO dto = new FreitextDTO();
        dto.setVocabularyId(voc.getVocabularyId());
        dto.setQuestion(voc.getGermanWord());
        dto.setAnswer(voc.getEnglishWord());
        dto.setHint(hint);

        Exercise exercise = new Exercise();
        exercise.setExerciseContentDTO(dto);
        if (course == null) {
            throw new IllegalArgumentException("Kurs darf nicht null sein!");
        }
        exercise.setCourse(course);

        try {
            exerciseRepository.saveAndFlush(exercise);
            System.out.println("Freitext-Übung erfolgreich gespeichert: " + englishWord);
        } catch (Exception e) {
            System.err.println("Fehler beim Speichern von Freitext " + englishWord + ": " + e.getMessage());
        }
    }

    /**
     * Diese Methode nimmt einen String für den deutschen Satz und einen String für
     * den englischen Satz
     * und ein Objekt vom Typ Course,
     * um eine Satzbau-Aufgabe zu erstellen.
     * 
     * @param germanSentence  String
     * @param englishSentence String
     * @param course          Course
     */
    @Transactional
    public void createSatzbauExercise(String germanSentence, String englishSentence, Course course) {
        SatzbauDTO dto = new SatzbauDTO();
        dto.setQuestion(germanSentence);
        dto.setAnswer(englishSentence);

        Exercise exercise = new Exercise();
        exercise.setExerciseContentDTO(dto);
        if (course == null) {
            throw new IllegalArgumentException("Kurs darf nicht null sein!");
        }
        exercise.setCourse(course);

        try {
            exerciseRepository.saveAndFlush(exercise);
            System.out.println("Satzbau-Übung erfolgreich gespeichert: " + germanSentence);
        } catch (Exception e) {
            System.err.println("Fehler beim Speichern von Satzbau " + germanSentence + ": " + e.getMessage());
        }
    }

    /**
     * Diese Methode erstellt eine MultipleChoice-Aufgabe, anhand des englischen
     * Wortes und dem Kurs.
     * 
     * @param englishWord  String
     * @param askIfCorrect boolean
     * @param course       Course
     */
    @Transactional
    public void createMultipleChoiceExercise(String englishWord, boolean askIfCorrect, Course course) {
        java.util.Optional<Vocabulary> vocOptional = vocabularyRepository.findByEnglishWord(englishWord);
        if (vocOptional.isEmpty()) {
            System.out.println("WARNUNG: Vokabel " + englishWord + " fehlt!");
            return;
        }
        Vocabulary voc = vocOptional.get();

        // Lade ähnliche Vokabeln für falsche Antworten
        List<Vocabulary> similarVocs = vocabularyService.loadVocabularyForSingleChoice(voc.getEnglishWord(),
                voc.getDifficulty(), false);

        List<String> correctAnswers = new ArrayList<>();
        correctAnswers.add(voc.getGermanWord());

        List<String> falseAnswers = new ArrayList<>();
        for (Vocabulary v : similarVocs) {
            if (falseAnswers.size() < 3) {
                falseAnswers.add(v.getGermanWord());
            }
        }

        MultipleChoiceDTO dto = new MultipleChoiceDTO();
        dto.setQuestion(askIfCorrect ? "Wähle die richtigen Übersetzungen für \"" + voc.getEnglishWord() + "\":"
                : "Wähle die falschen Übersetzungen für \"" + voc.getEnglishWord() + "\":");
        dto.setAnswer(voc.getGermanWord());

        // Multiple Choice hat answers und falseAnswers Arrays
        List<String> allOptions = new ArrayList<>();
        allOptions.addAll(correctAnswers);
        allOptions.addAll(falseAnswers);
        dto.setOptions(allOptions);

        Exercise exercise = new Exercise();
        exercise.setExerciseContentDTO(dto);
        if (course == null) {
            throw new IllegalArgumentException("Kurs darf nicht null sein!");
        }
        exercise.setCourse(course);

        try {
            exerciseRepository.saveAndFlush(exercise);
            System.out.println("MultipleChoice-Übung erfolgreich gespeichert: " + englishWord);
        } catch (Exception e) {
            System.err.println("Fehler beim Speichern von MultipleChoice " + englishWord + ": " + e.getMessage());
        }
    }
}
