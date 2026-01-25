package com.sep.sep_backend.configuration;

import com.sep.sep_backend.course.Course;
import com.sep.sep_backend.courseVocabulary.CourseVocabulary;
import com.sep.sep_backend.user.User;
import com.sep.sep_backend.user.UserRepository;
import com.sep.sep_backend.user.UserService;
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
    @Order(2)
    CommandLineRunner courseInit(CourseRepository courseRepository,
                                 CourseVocabularyRepository courseVocabularyRepository,
                                 VocabularyRepository vocabularyRepository,
                                 UserService userService, UserRepository userRepository) {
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

            User user = new User();
            user.setFirstName("Hamid");
            user.setLastName("Bouzaka");
            user.setUsername("Siuu");
            user.setPasswordHash("aaaaaaaa");
            user.setLevel(4);
            user.setCurrentXp(10);
            User existingUser = userRepository.findByUsername(user.getUsername()).orElse(null);
            if (existingUser == null) {
                existingUser = userRepository.save(user);
                userService.createUserVocabularyEntry(existingUser);
                userService.createVisitedCourseEntry(existingUser);
            }
            User user1 = new User();
            user1.setFirstName("Olaf");
            user1.setLastName("Beans");
            user1.setUsername("Messi");
            user1.setPasswordHash("aaaaaaaa");
            user1.setLevel(8);
            user1.setCurrentXp(14);
            User existingUser1 = userRepository.findByUsername(user1.getUsername()).orElse(null);
            if (existingUser1 == null) {
                existingUser1 = userRepository.save(user1);
                userService.createUserVocabularyEntry(existingUser1);
                userService.createVisitedCourseEntry(existingUser1);
            }
            User user2 = new User();
            user2.setFirstName("Friedrich");
            user2.setLastName("Schmerz");
            user2.setUsername("Ronaldo");
            user2.setPasswordHash("aaaaaaaa");
            user2.setLevel(15);
            user2.setCurrentXp(15);
            User existingUser2 = userRepository.findByUsername(user2.getUsername()).orElse(null);
            if (existingUser2 == null) {
                existingUser2 = userRepository.save(user2);
                userService.createUserVocabularyEntry(existingUser2);
                userService.createVisitedCourseEntry(existingUser2);
            }
            User user3 = new User();
            user3.setFirstName("Deut");
            user3.setLastName("sch");
            user3.setUsername("SEP");
            user3.setPasswordHash("aaaaaaaa");
            user3.setLevel(100);
            user3.setCurrentXp(80);
            User existingUser3 = userRepository.findByUsername(user3.getUsername()).orElse(null);
            if (existingUser3 == null) {
                existingUser3 = userRepository.save(user3);
                userService.createUserVocabularyEntry(existingUser3);
                userService.createVisitedCourseEntry(existingUser3);
            }
            User user4 = new User();
            user4.setFirstName("Test");
            user4.setLastName("Für");
            user4.setUsername("Todo");
            user4.setPasswordHash("aaaaaaaa");
            user4.setLevel(100);
            user4.setCurrentXp(80);
            User existingUser5 = userRepository.findByUsername(user4.getUsername()).orElse(null);
            if (existingUser5 == null) {
                existingUser5 = userRepository.save(user4);
                userService.createUserVocabularyEntry(existingUser5);
                userService.createVisitedCourseEntry(existingUser5);
            }
        };
    }
}
