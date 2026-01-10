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

import java.util.List;
import java.util.Optional;

@Configuration
public class DataInitializer {
    @Bean
    CommandLineRunner init(VocabularyRepository vocabularyRepository, CourseRepository courseRepository,
            CourseVocabularyRepository courseVocabularyRepository) {
        return args -> {

            if (!vocabularyRepository.existsByEnglishWord("Banana")) {
                vocabularyRepository.save(new Vocabulary("Banane", "Banana", "Banane", "easy"));
            }
            if (!vocabularyRepository.existsByEnglishWord("Holiday")) {
                vocabularyRepository.save(new Vocabulary("Urlaub", "Holiday", "Vacances", "easy"));
            }
            if (!vocabularyRepository.existsByEnglishWord("Lunch")) {
                vocabularyRepository.save(new Vocabulary("Mittagessen", "Lunch", "Déjeuner", "easy"));
            }
            if (!vocabularyRepository.existsByEnglishWord("Breakfast")) {
                vocabularyRepository.save(new Vocabulary("Frühstück", "Breakfast", "Petit Déjeuner", "easy"));
            }
            if (!vocabularyRepository.existsByEnglishWord("Summer")) {
                vocabularyRepository.save(new Vocabulary("Sommer", "Summer", "Été", "easy"));
            }
            if (!vocabularyRepository.existsByEnglishWord("Boat")) {
                vocabularyRepository.save(new Vocabulary("Boot", "Boat", "Bateau", "easy"));
            }
            if (!vocabularyRepository.existsByEnglishWord("Water")) {
                vocabularyRepository.save(new Vocabulary("Wasser", "Water", "Eau", "easy"));
            }
            if (!vocabularyRepository.existsByEnglishWord("hot")) {
                vocabularyRepository.save(new Vocabulary("heiß", "hot", "Chaud", "easy"));
            }
            if (!vocabularyRepository.existsByEnglishWord("is")) {
                vocabularyRepository.save(new Vocabulary("ist", "is", "est", "easy"));
            }
            if (!vocabularyRepository.existsByEnglishWord("The")) {
                vocabularyRepository.save(new Vocabulary("Der/Die/Das", "The", "Le/La/Les", "easy"));
            }
            if (!vocabularyRepository.existsByEnglishWord("Where")) {
                vocabularyRepository.save(new Vocabulary("Wo", "Where", "Où", "easy"));
            }
            if (!vocabularyRepository.existsByEnglishWord("happy")) {
                vocabularyRepository.save(new Vocabulary("glücklich", "happy", "Heureux", "easy"));
            }
            if (!vocabularyRepository.existsByEnglishWord("I")) {
                vocabularyRepository.save(new Vocabulary("Ich", "I", "Je", "easy"));
            }
            if (!vocabularyRepository.existsByEnglishWord("am")) {
                vocabularyRepository.save(new Vocabulary("bin", "am", "suis", "easy"));
            }
            if (!vocabularyRepository.existsByEnglishWord("old")) {
                vocabularyRepository.save(new Vocabulary("alt", "old", "Vieux", "easy"));
            }
            if (!vocabularyRepository.existsByEnglishWord("House")) {
                vocabularyRepository.save(new Vocabulary("Haus", "House", "Maison", "easy"));
            }
            if (!vocabularyRepository.existsByEnglishWord("Sun")) {
                vocabularyRepository.save(new Vocabulary("Sonne", "Sun", "Soleil", "easy"));
            }
            if (!vocabularyRepository.existsByEnglishWord("Food")) {
                vocabularyRepository.save(new Vocabulary("Essen", "Food", "Nourriture", "easy"));
            }
            if (!vocabularyRepository.existsByEnglishWord("Table")) {
                vocabularyRepository.save(new Vocabulary("Tisch", "Table", "Table", "easy"));
            }
            if (!vocabularyRepository.existsByEnglishWord("Chair")) {
                vocabularyRepository.save(new Vocabulary("Stuhl", "Chair", "Chaise", "easy"));
            }
            if (!vocabularyRepository.existsByEnglishWord("I am learning Java")) {
                vocabularyRepository
                        .save(new Vocabulary("Ich lerne Java", "I am learning Java", "J'apprends Java", "easy"));
            }

            if (!vocabularyRepository.existsByEnglishWord("She drinks coffee every morning")) {
                vocabularyRepository.save(new Vocabulary("Sie trinkt jeden Morgen Kaffee",
                        "She drinks coffee every morning", "Elle boit du café tous les matins", "easy"));
            }

            if (!vocabularyRepository.existsByEnglishWord("We are developing a web application")) {
                vocabularyRepository.save(new Vocabulary("Wir entwickeln eine Webanwendung",
                        "We are developing a web application", "Nous développons une application web", "medium"));
            }

            if (!vocabularyRepository.existsByEnglishWord("The application failed to start")) {
                vocabularyRepository.save(new Vocabulary("Die Anwendung konnte nicht gestartet werden",
                        "The application failed to start", "L'application n'a pas pu démarrer", "medium"));
            }

            if (!vocabularyRepository.existsByEnglishWord("He forgot to save the file")) {
                vocabularyRepository.save(new Vocabulary("Er hat vergessen, die Datei zu speichern",
                        "He forgot to save the file", "Il a oublié d'enregistrer le fichier", "easy"));
            }

            if (!vocabularyRepository.existsByEnglishWord("Spring Boot simplifies backend development")) {
                vocabularyRepository.save(new Vocabulary("Spring Boot vereinfacht die Backend-Entwicklung",
                        "Spring Boot simplifies backend development", "Spring Boot simplifie le développement backend",
                        "medium"));
            }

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
}
