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
import com.sep.sep_backend.UserVocabulary.UserVocabulary;
import com.sep.sep_backend.UserVocabulary.UserVocabularyRepository;
import com.sep.sep_backend.user.User;
import com.sep.sep_backend.user.UserRepository;

import java.util.List;
import java.util.Optional;

@Configuration
public class DataInitializer {
    @Bean
    CommandLineRunner init (VocabularyRepository vocabularyRepository, CourseRepository courseRepository,
                            CourseVocabularyRepository courseVocabularyRepository, UserVocabularyRepository userVocabularyRepository,
                            UserRepository userRepository) {
        return args -> {

        if(!vocabularyRepository.existsByEnglishWord("Banana")) {
            vocabularyRepository.save(new Vocabulary("Banane","Banana", "easy"));
        }
        if(!vocabularyRepository.existsByEnglishWord("Holiday")) {
            vocabularyRepository.save(new Vocabulary("Urlaub", "Holiday", "easy"));
        }
        if(!vocabularyRepository.existsByEnglishWord("Lunch")) {
            vocabularyRepository.save(new Vocabulary("Mittagessen", "Lunch", "easy"));
        }
        if(!vocabularyRepository.existsByEnglishWord("Breakfast")){
            vocabularyRepository.save(new Vocabulary("Frühstück", "Breakfast", "easy"));
        }
        if(!vocabularyRepository.existsByEnglishWord("Summer")) {
            vocabularyRepository.save(new Vocabulary("Sommer", "Summer", "easy"));
        }
        if(!vocabularyRepository.existsByEnglishWord("Boat")) {
            vocabularyRepository.save(new Vocabulary("Boot", "Boat", "easy"));
        }
        if(!vocabularyRepository.existsByEnglishWord("Water")) {
            vocabularyRepository.save(new Vocabulary("Wasser", "Water", "easy"));
        }
        if(!vocabularyRepository.existsByEnglishWord("hot")) {
            vocabularyRepository.save(new Vocabulary("heiß", "hot", "easy"));
        }
        if(!vocabularyRepository.existsByEnglishWord("is")) {
            vocabularyRepository.save(new Vocabulary("ist", "is", "easy"));
        }
        if(!vocabularyRepository.existsByEnglishWord("The")) {
            vocabularyRepository.save(new Vocabulary("Der/Die/Das", "The", "easy"));
        }
        if(!vocabularyRepository.existsByEnglishWord("Where")) {
            vocabularyRepository.save(new Vocabulary("Wo", "Where", "easy"));
        }
        if(!vocabularyRepository.existsByEnglishWord("happy")) {
            vocabularyRepository.save(new Vocabulary("glücklich", "happy", "easy"));
        }
        if(!vocabularyRepository.existsByEnglishWord("I")) {
            vocabularyRepository.save(new Vocabulary("Ich", "I", "easy"));
        }
        if(!vocabularyRepository.existsByEnglishWord("am")) {
            vocabularyRepository.save(new Vocabulary("bin", "am", "easy"));
        }
        if(!vocabularyRepository.existsByEnglishWord("old")) {
            vocabularyRepository.save(new Vocabulary("alt", "old", "easy"));
        }
        if(!vocabularyRepository.existsByEnglishWord("House")) {
            vocabularyRepository.save(new Vocabulary("Haus", "House", "easy"));
        }
        if(!vocabularyRepository.existsByEnglishWord("Sun")) {
            vocabularyRepository.save(new Vocabulary("Sonne", "Sun", "easy"));
        }
        if(!vocabularyRepository.existsByEnglishWord("Food")) {
            vocabularyRepository.save(new Vocabulary("Essen", "Food", "easy"));
        }
        if(!vocabularyRepository.existsByEnglishWord("Table")) {
            vocabularyRepository.save(new Vocabulary("Tisch", "Table", "easy"));
        }
        if(!vocabularyRepository.existsByEnglishWord("Chair")) {
            vocabularyRepository.save(new Vocabulary("Stuhl", "Chair", "easy"));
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
