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
    CommandLineRunner init (VocabularyRepository vocabularyRepository, CourseRepository courseRepository,
                            CourseVocabularyRepository courseVocabularyRepository
                            ) {
        return args -> {

        if(!vocabularyRepository.existsByEnglishWord("Banana")) {
            vocabularyRepository.save(new Vocabulary("Banane","Banana", "easy", false));
        }
        if(!vocabularyRepository.existsByEnglishWord("Holiday")) {
            vocabularyRepository.save(new Vocabulary("Urlaub", "Holiday", "easy", false));
        }
        if(!vocabularyRepository.existsByEnglishWord("Lunch")) {
            vocabularyRepository.save(new Vocabulary("Mittagessen", "Lunch", "easy", false));
        }
        if(!vocabularyRepository.existsByEnglishWord("Breakfast")){
            vocabularyRepository.save(new Vocabulary("Frühstück", "Breakfast", "easy", false));
        }
        if(!vocabularyRepository.existsByEnglishWord("Summer")) {
            vocabularyRepository.save(new Vocabulary("Sommer", "Summer", "easy", false));
        }
        if(!vocabularyRepository.existsByEnglishWord("Boat")) {
            vocabularyRepository.save(new Vocabulary("Boot", "Boat", "easy", false));
        }
        if(!vocabularyRepository.existsByEnglishWord("Water")) {
            vocabularyRepository.save(new Vocabulary("Wasser", "Water", "easy", false));
        }
        if(!vocabularyRepository.existsByEnglishWord("hot")) {
            vocabularyRepository.save(new Vocabulary("heiß", "hot", "easy", false));
        }
        if(!vocabularyRepository.existsByEnglishWord("is")) {
            vocabularyRepository.save(new Vocabulary("ist", "is", "easy", false));
        }
        if(!vocabularyRepository.existsByEnglishWord("The")) {
            vocabularyRepository.save(new Vocabulary("Der/Die/Das", "The", "easy", false));
        }
        if(!vocabularyRepository.existsByEnglishWord("Where")) {
            vocabularyRepository.save(new Vocabulary("Wo", "Where", "easy", false));
        }
        if(!vocabularyRepository.existsByEnglishWord("happy")) {
            vocabularyRepository.save(new Vocabulary("glücklich", "happy", "easy", false));
        }
        if(!vocabularyRepository.existsByEnglishWord("I")) {
            vocabularyRepository.save(new Vocabulary("Ich", "I", "easy", false));
        }
        if(!vocabularyRepository.existsByEnglishWord("am")) {
            vocabularyRepository.save(new Vocabulary("bin", "am", "easy",false));
        }
        if(!vocabularyRepository.existsByEnglishWord("old")) {
            vocabularyRepository.save(new Vocabulary("alt", "old", "easy",false));
        }
        if(!vocabularyRepository.existsByEnglishWord("House")) {
            vocabularyRepository.save(new Vocabulary("Haus", "House", "easy",false));
        }
        if(!vocabularyRepository.existsByEnglishWord("Sun")) {
            vocabularyRepository.save(new Vocabulary("Sonne", "Sun", "easy",false));
        }
        if(!vocabularyRepository.existsByEnglishWord("Food")) {
            vocabularyRepository.save(new Vocabulary("Essen", "Food", "easy",false));
        }
        if(!vocabularyRepository.existsByEnglishWord("Table")) {
            vocabularyRepository.save(new Vocabulary("Tisch", "Table", "easy",false));
        }
        if(!vocabularyRepository.existsByEnglishWord("Chair")) {
            vocabularyRepository.save(new Vocabulary("Stuhl", "Chair", "easy",false));
        }
        if (!vocabularyRepository.existsByEnglishWord("I am learning Java")) {
            vocabularyRepository.save(new Vocabulary("Ich lerne Java", "I am learning Java", "easy",true));
        }

        if (!vocabularyRepository.existsByEnglishWord("She drinks coffee every morning")) {
            vocabularyRepository.save(new Vocabulary("Sie trinkt jeden Morgen Kaffee", "She drinks coffee every morning", "easy",true));
        }

        if (!vocabularyRepository.existsByEnglishWord("We are developing a web application")) {
            vocabularyRepository.save(new Vocabulary("Wir entwickeln eine Webanwendung", "We are developing a web application", "medium",true));
        }

        if (!vocabularyRepository.existsByEnglishWord("The application failed to start")) {
            vocabularyRepository.save(new Vocabulary("Die Anwendung konnte nicht gestartet werden", "The application failed to start", "medium",true));
        }

        if (!vocabularyRepository.existsByEnglishWord("He forgot to save the file")) {
            vocabularyRepository.save(new Vocabulary("Er hat vergessen, die Datei zu speichern", "He forgot to save the file", "easy",true));
        }

        if (!vocabularyRepository.existsByEnglishWord("Spring Boot simplifies backend development")) {
            vocabularyRepository.save(new Vocabulary("Spring Boot vereinfacht die Backend-Entwicklung", "Spring Boot simplifies backend development", "medium",true));
        }


        //Kurse
        if(!courseRepository.existsByCourseName("Anfängerkurs")) {
            courseRepository.save(new Course("Anfängerkurs"));
        }
        if (!courseRepository.existsByCourseName("Fortgeschrittenenkurs")) {
            courseRepository.save(new Course("Fortgeschrittenenkurs"));
        }
        if(!courseRepository.existsByCourseName("Expertenkurs")) {
            courseRepository.save(new Course("Expertenkurs"));
        }

        //Hier wird die Join-Tabelle erstellt von CourseVocabulary erstellt. Erstmal nur für Anfänge,
            // weil ich nur einfache Vokabeln erstellt habe. Zuerst wird Anfängerkurs gesucht und in Course Objekt gespeichert,
            // anschließend wird mittels einer Schleife alle Vokabeln auf den Kurs gejoint.

        if(courseVocabularyRepository.findAll().isEmpty()) {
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
