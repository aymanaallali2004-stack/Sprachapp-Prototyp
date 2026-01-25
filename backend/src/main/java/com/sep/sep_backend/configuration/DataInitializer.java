package com.sep.sep_backend.configuration;

import com.sep.sep_backend.user.User;
import com.sep.sep_backend.user.UserRepository;
import com.sep.sep_backend.user.UserService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import com.sep.sep_backend.vocabulary.Vocabulary;
import com.sep.sep_backend.vocabulary.VocabularyRepository;
import com.sep.sep_backend.course.Course;
import com.sep.sep_backend.course.CourseRepository;
import com.sep.sep_backend.courseVocabulary.CourseVocabulary;
import com.sep.sep_backend.courseVocabulary.CourseVocabularyRepository;
import org.springframework.core.annotation.Order;

import java.util.List;
import java.util.Optional;

@Configuration
public class DataInitializer {
    /**
     * Erstellt Vokabeln für unsere Vokabel-Tabelle.
     * @param vocabularyRepository VocabularyRepository
     *
     */
    @Bean
    @Order(1)
    CommandLineRunner init(VocabularyRepository vocabularyRepository, CourseRepository courseRepository,
            CourseVocabularyRepository courseVocabularyRepository,
                           UserRepository userRepository,
                           UserService userService) {
        return args -> {

            createOrUpdateVocabulary(vocabularyRepository, "Banane", "Banana", "Banane", "easy", false);
            createOrUpdateVocabulary(vocabularyRepository, "Urlaub", "Holiday", "Vacances", "easy", false);
            createOrUpdateVocabulary(vocabularyRepository, "Mittagessen", "Lunch", "Déjeuner", "easy", false);
            createOrUpdateVocabulary(vocabularyRepository, "Frühstück", "Breakfast", "Petit Déjeuner", "easy", false);
            createOrUpdateVocabulary(vocabularyRepository, "Sommer", "Summer", "Été", "easy", false);
            createOrUpdateVocabulary(vocabularyRepository, "Boot", "Boat", "Bateau", "easy", false);
            createOrUpdateVocabulary(vocabularyRepository, "Wasser", "Water", "Eau", "easy", false);
            createOrUpdateVocabulary(vocabularyRepository, "heiß", "hot", "Chaud", "easy", false);
            createOrUpdateVocabulary(vocabularyRepository, "ist", "is", "est", "easy", false);
            createOrUpdateVocabulary(vocabularyRepository, "Der/Die/Das", "The", "Le/La/Les", "easy", false);
            createOrUpdateVocabulary(vocabularyRepository, "Wo", "Where", "Où", "easy", false);
            createOrUpdateVocabulary(vocabularyRepository, "glücklich", "happy", "Heureux", "easy", false);
            createOrUpdateVocabulary(vocabularyRepository, "Ich", "I", "Je", "easy", false);
            createOrUpdateVocabulary(vocabularyRepository, "bin", "am", "suis", "easy", false);
            createOrUpdateVocabulary(vocabularyRepository, "alt", "old", "Vieux", "easy", false);
            createOrUpdateVocabulary(vocabularyRepository, "Haus", "House", "Maison", "easy", false);
            createOrUpdateVocabulary(vocabularyRepository, "Sonne", "Sun", "Soleil", "easy", false);
            createOrUpdateVocabulary(vocabularyRepository, "Essen", "Food", "Nourriture", "easy", false);
            createOrUpdateVocabulary(vocabularyRepository, "Tisch", "Table", "Table", "easy", false);
            createOrUpdateVocabulary(vocabularyRepository, "Stuhl", "Chair", "Chaise", "easy", false);

            createOrUpdateVocabulary(vocabularyRepository, "Ich lerne Java", "I am learning Java", "J'apprends Java",
                    "easy", true);
            createOrUpdateVocabulary(vocabularyRepository, "Sie trinkt jeden Morgen Kaffee",
                    "She drinks coffee every morning", "Elle boit du café tous les matins", "easy", true);
            createOrUpdateVocabulary(vocabularyRepository, "Wir entwickeln eine Webanwendung",
                    "We are developing a web application", "Nous développons une application web", "medium", true);
            createOrUpdateVocabulary(vocabularyRepository, "Die Anwendung konnte nicht gestartet werden",
                    "The application failed to start", "L'application n'a pas pu démarrer", "medium", true);
            createOrUpdateVocabulary(vocabularyRepository, "Er hat vergessen, die Datei zu speichern",
                    "He forgot to save the file", "Il a oublié d'enregistrer le fichier", "easy", true);
            createOrUpdateVocabulary(vocabularyRepository, "Spring Boot vereinfacht die Backend-Entwicklung",
                    "Spring Boot simplifies backend development", "Spring Boot simplifie le développement backend",
                    "medium", true);

            // Kurse
            if (!courseRepository.existsByCourseName("Anfängerkurs")) {
                courseRepository.save(new Course("Anfängerkurs"));
            }
            if (!courseRepository.existsByCourseName("Fortgeschrittenenkurs")) {
                courseRepository.save(new Course("Fortgeschrittenenkurs"));
            }
            if (!courseRepository.existsByCourseName("Expertenkurs")) {
                courseRepository.save(new Course("Expertenkurs"));
            }

            // Hier wird die Join-Tabelle erstellt von CourseVocabulary erstellt. Erstmal
            // nur für Anfänge,
            // weil ich nur einfache Vokabeln erstellt habe. Zuerst wird Anfängerkurs
            // gesucht und in Course Objekt gespeichert,
            // anschließend wird mittels einer Schleife alle Vokabeln auf den Kurs gejoint.

            if (courseVocabularyRepository.findAll().isEmpty()) {
                Optional<Course> beginner = Optional.ofNullable(courseRepository.findByCourseName("Anfängerkurs"));
                if (beginner.isPresent()) {
                    Course course = beginner.get();

                    List<Vocabulary> easyVocs = vocabularyRepository.findVocabularyByDifficulty("easy");

                    for (Vocabulary vocs : easyVocs) {
                        CourseVocabulary courseVocabulary = new CourseVocabulary();
                        courseVocabulary.setCourse(course);
                        courseVocabulary.setVocabulary(vocs);
                        courseVocabularyRepository.save(courseVocabulary);
                    }
                } else {
                    System.out.println("Anfängerkurs existiert nicht!");
                }
            }
        };
    }

    private void createOrUpdateVocabulary(VocabularyRepository repository, String german, String english, String french,
            String difficulty, boolean isPhrase) {
        Optional<Vocabulary> existing = repository.findByEnglishWord(english);
        if (existing.isPresent()) {
            Vocabulary v = existing.get();
            boolean changed = false;

            if (v.getFrenchWord() == null || !v.getFrenchWord().equals(french)) {
                v.setFrenchWord(french);
                changed = true;
            }
            if (!v.isPhrase() == isPhrase) {
                v.setPhrase(isPhrase);
                changed = true;
            }

            // Ensure other fields are up to date too if needed
            if (v.getGermanWord() == null || !v.getGermanWord().equals(german)) {
                v.setGermanWord(german);
                changed = true;
            }
            if (v.getDifficulty() == null || !v.getDifficulty().equals(difficulty)) {
                v.setDifficulty(difficulty);
                changed = true;
            }

            if (changed) {
                repository.save(v);
            }
        } else {
            Vocabulary v = new Vocabulary(german, english, french, difficulty);
            v.setPhrase(isPhrase);
            repository.save(v);
        }
    }
}
