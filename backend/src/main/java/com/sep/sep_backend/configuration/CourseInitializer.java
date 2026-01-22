package com.sep.sep_backend.configuration;

import com.sep.sep_backend.course.Course;
import com.sep.sep_backend.courseVocabulary.CourseVocabulary;
import com.sep.sep_backend.vocabulary.Vocabulary;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import com.sep.sep_backend.course.CourseRepository;
import com.sep.sep_backend.courseVocabulary.CourseVocabularyRepository;
import com.sep.sep_backend.vocabulary.VocabularyRepository;
import org.springframework.core.annotation.Order;

import java.util.List;
import java.util.Optional;

@Configuration
public class CourseInitializer {
    /**
     * Erstellt Kurse und eine Join-Tabelle für Kurs-Vokabeln.
     *
     * @param courseRepository CourseRepository
     * @param courseVocabularyRepository CourseVocabularyRepository
     * @param vocabularyRepository VocabularyRepository
     *
     */
    @Bean
    @Order(1)
    CommandLineRunner courseInit(CourseRepository courseRepository,
            CourseVocabularyRepository courseVocabularyRepository,
            VocabularyRepository vocabularyRepository) {
        return args -> {

            // Kurse
            if (!courseRepository.existsByCourseName("Anfängerkurs")) {
                courseRepository.saveAndFlush(new Course("Anfängerkurs"));
            }
            if (!courseRepository.existsByCourseName("Fortgeschrittenenkurs")) {
                courseRepository.saveAndFlush(new Course("Fortgeschrittenenkurs"));
            }
            if (!courseRepository.existsByCourseName("Expertenkurs")) {
                courseRepository.saveAndFlush(new Course("Expertenkurs"));
            }
            if (!courseRepository.existsByCourseName("Französisch Anfängerkurs")) {
                courseRepository.saveAndFlush(new Course("Französisch Anfängerkurs"));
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
                        courseVocabularyRepository.saveAndFlush(courseVocabulary);
                    }
                } else {
                    System.out.println("Anfängerkurs existiert nicht!");
                }
            }
        };
    }
}
