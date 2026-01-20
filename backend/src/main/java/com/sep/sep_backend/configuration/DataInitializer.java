package com.sep.sep_backend.configuration;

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
    @Bean
    @Order(1)
    CommandLineRunner init(VocabularyRepository vocabularyRepository, CourseRepository courseRepository,
            CourseVocabularyRepository courseVocabularyRepository) {
        return args -> {

            createOrUpdateVocabulary(vocabularyRepository, "Banane", "Banana", "Banane", "easy");
            createOrUpdateVocabulary(vocabularyRepository, "Urlaub", "Holiday", "Vacances", "easy");
            createOrUpdateVocabulary(vocabularyRepository, "Mittagessen", "Lunch", "Déjeuner", "easy");
            createOrUpdateVocabulary(vocabularyRepository, "Frühstück", "Breakfast", "Petit Déjeuner", "easy");
            createOrUpdateVocabulary(vocabularyRepository, "Sommer", "Summer", "Été", "easy");
            createOrUpdateVocabulary(vocabularyRepository, "Boot", "Boat", "Bateau", "easy");
            createOrUpdateVocabulary(vocabularyRepository, "Wasser", "Water", "Eau", "easy");
            createOrUpdateVocabulary(vocabularyRepository, "heiß", "hot", "Chaud", "easy");
            createOrUpdateVocabulary(vocabularyRepository, "ist", "is", "est", "easy");
            createOrUpdateVocabulary(vocabularyRepository, "Der/Die/Das", "The", "Le/La/Les", "easy");
            createOrUpdateVocabulary(vocabularyRepository, "Wo", "Where", "Où", "easy");
            createOrUpdateVocabulary(vocabularyRepository, "glücklich", "happy", "Heureux", "easy");
            createOrUpdateVocabulary(vocabularyRepository, "Ich", "I", "Je", "easy");
            createOrUpdateVocabulary(vocabularyRepository, "bin", "am", "suis", "easy");
            createOrUpdateVocabulary(vocabularyRepository, "alt", "old", "Vieux", "easy");
            createOrUpdateVocabulary(vocabularyRepository, "Haus", "House", "Maison", "easy");
            createOrUpdateVocabulary(vocabularyRepository, "Sonne", "Sun", "Soleil", "easy");
            createOrUpdateVocabulary(vocabularyRepository, "Essen", "Food", "Nourriture", "easy");
            createOrUpdateVocabulary(vocabularyRepository, "Tisch", "Table", "Table", "easy");
            createOrUpdateVocabulary(vocabularyRepository, "Stuhl", "Chair", "Chaise", "easy");

            createOrUpdateVocabulary(vocabularyRepository, "Ich lerne Java", "I am learning Java", "J'apprends Java",
                    "easy");
            createOrUpdateVocabulary(vocabularyRepository, "Sie trinkt jeden Morgen Kaffee",
                    "She drinks coffee every morning", "Elle boit du café tous les matins", "easy");
            createOrUpdateVocabulary(vocabularyRepository, "Wir entwickeln eine Webanwendung",
                    "We are developing a web application", "Nous développons une application web", "medium");
            createOrUpdateVocabulary(vocabularyRepository, "Die Anwendung konnte nicht gestartet werden",
                    "The application failed to start", "L'application n'a pas pu démarrer", "medium");
            createOrUpdateVocabulary(vocabularyRepository, "Er hat vergessen, die Datei zu speichern",
                    "He forgot to save the file", "Il a oublié d'enregistrer le fichier", "easy");
            createOrUpdateVocabulary(vocabularyRepository, "Spring Boot vereinfacht die Backend-Entwicklung",
                    "Spring Boot simplifies backend development", "Spring Boot simplifie le développement backend",
                    "medium");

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
            String difficulty) {
        Optional<Vocabulary> existing = repository.findByEnglishWord(english);
        if (existing.isPresent()) {
            Vocabulary v = existing.get();
            if (v.getFrenchWord() == null || !v.getFrenchWord().equals(french)) {
                v.setFrenchWord(french);
                // Ensure other fields are up to date too if needed
                v.setGermanWord(german);
                v.setDifficulty(difficulty);
                repository.save(v);
            }
        } else {
            repository.save(new Vocabulary(german, english, french, difficulty));
        }
    }
}
