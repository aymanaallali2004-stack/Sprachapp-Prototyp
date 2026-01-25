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
