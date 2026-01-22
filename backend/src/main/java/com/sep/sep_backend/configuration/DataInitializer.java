package com.sep.sep_backend.configuration;

import com.sep.sep_backend.user.User;
import com.sep.sep_backend.user.UserRepository;
import com.sep.sep_backend.user.UserService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import com.sep.sep_backend.vocabulary.Vocabulary;
import com.sep.sep_backend.vocabulary.VocabularyRepository;
import org.springframework.core.annotation.Order;


@Configuration
public class DataInitializer {
    /**
     * Erstellt Vokabeln für unsere Vokabel-Tabelle.
     * @param vocabularyRepository VocabularyRepository
     *
     */
    @Bean
    @Order(1)
    CommandLineRunner dataInit(VocabularyRepository vocabularyRepository,
                               UserRepository userRepository,
                               UserService userService) {
        return args -> {

            if (!vocabularyRepository.existsByEnglishWord("Banana")) {
                vocabularyRepository.saveAndFlush(new Vocabulary("Banane", "Banana", "easy", false));
            }
            if (!vocabularyRepository.existsByEnglishWord("Holiday")) {
                vocabularyRepository.saveAndFlush(new Vocabulary("Urlaub", "Holiday", "easy", false));
            }
            if (!vocabularyRepository.existsByEnglishWord("Lunch")) {
                vocabularyRepository.saveAndFlush(new Vocabulary("Mittagessen", "Lunch", "easy", false));
            }
            if (!vocabularyRepository.existsByEnglishWord("Breakfast")) {
                vocabularyRepository.saveAndFlush(new Vocabulary("Frühstück", "Breakfast", "easy", false));
            }
            if (!vocabularyRepository.existsByEnglishWord("Summer")) {
                vocabularyRepository.saveAndFlush(new Vocabulary("Sommer", "Summer", "easy", false));
            }
            if (!vocabularyRepository.existsByEnglishWord("Boat")) {
                vocabularyRepository.saveAndFlush(new Vocabulary("Boot", "Boat", "easy", false));
            }
            if (!vocabularyRepository.existsByEnglishWord("Water")) {
                vocabularyRepository.saveAndFlush(new Vocabulary("Wasser", "Water", "easy", false));
            }
            if (!vocabularyRepository.existsByEnglishWord("hot")) {
                vocabularyRepository.saveAndFlush(new Vocabulary("heiß", "hot", "easy", false));
            }
            if (!vocabularyRepository.existsByEnglishWord("is")) {
                vocabularyRepository.saveAndFlush(new Vocabulary("ist", "is", "easy", false));
            }
            if (!vocabularyRepository.existsByEnglishWord("The")) {
                vocabularyRepository.saveAndFlush(new Vocabulary("Der/Die/Das", "The", "easy", false));
            }
            if (!vocabularyRepository.existsByEnglishWord("Where")) {
                vocabularyRepository.saveAndFlush(new Vocabulary("Wo", "Where", "easy", false));
            }
            if (!vocabularyRepository.existsByEnglishWord("happy")) {
                vocabularyRepository.saveAndFlush(new Vocabulary("glücklich", "happy", "easy", false));
            }
            if (!vocabularyRepository.existsByEnglishWord("I")) {
                vocabularyRepository.saveAndFlush(new Vocabulary("Ich", "I", "easy", false));
            }
            if (!vocabularyRepository.existsByEnglishWord("am")) {
                vocabularyRepository.saveAndFlush(new Vocabulary("bin", "am", "easy", false));
            }
            if (!vocabularyRepository.existsByEnglishWord("old")) {
                vocabularyRepository.saveAndFlush(new Vocabulary("alt", "old", "easy", false));
            }
            if (!vocabularyRepository.existsByEnglishWord("House")) {
                vocabularyRepository.saveAndFlush(new Vocabulary("Haus", "House", "easy", false));
            }
            if (!vocabularyRepository.existsByEnglishWord("Sun")) {
                vocabularyRepository.saveAndFlush(new Vocabulary("Sonne", "Sun", "easy", false));
            }
            if (!vocabularyRepository.existsByEnglishWord("Food")) {
                vocabularyRepository.saveAndFlush(new Vocabulary("Essen", "Food", "easy", false));
            }
            if (!vocabularyRepository.existsByEnglishWord("Table")) {
                vocabularyRepository.saveAndFlush(new Vocabulary("Tisch", "Table", "easy", false));
            }
            if (!vocabularyRepository.existsByEnglishWord("Chair")) {
                vocabularyRepository.saveAndFlush(new Vocabulary("Stuhl", "Chair", "easy", false));
            }
            if (!vocabularyRepository.existsByEnglishWord("I am learning Java")) {
                vocabularyRepository.saveAndFlush(new Vocabulary("Ich lerne Java", "I am learning Java", "easy", true));
            }

            if (!vocabularyRepository.existsByEnglishWord("She drinks coffee every morning")) {
                vocabularyRepository.saveAndFlush(new Vocabulary("Sie trinkt jeden Morgen Kaffee",
                        "She drinks coffee every morning", "easy", true));
            }

            if (!vocabularyRepository.existsByEnglishWord("We are developing a web application")) {
                vocabularyRepository.saveAndFlush(new Vocabulary("Wir entwickeln eine Webanwendung",
                        "We are developing a web application", "medium", true));
            }

            if (!vocabularyRepository.existsByEnglishWord("The application failed to start")) {
                vocabularyRepository.saveAndFlush(new Vocabulary("Die Anwendung konnte nicht gestartet werden",
                        "The application failed to start", "medium", true));
            }

            if (!vocabularyRepository.existsByEnglishWord("He forgot to save the file")) {
                vocabularyRepository.saveAndFlush(new Vocabulary("Er hat vergessen, die Datei zu speichern",
                        "He forgot to save the file", "easy", true));
            }

            if (!vocabularyRepository.existsByEnglishWord("Spring Boot simplifies backend development")) {
                vocabularyRepository.saveAndFlush(new Vocabulary("Spring Boot vereinfacht die Backend-Entwicklung",
                        "Spring Boot simplifies backend development", "medium", true));
            }

            // Advanced Course Vocabulary (medium difficulty)
            if (!vocabularyRepository.existsByEnglishWord("Morning")) {
                vocabularyRepository.saveAndFlush(new Vocabulary("Morgen", "Morning", "medium", false));
            }
            if (!vocabularyRepository.existsByEnglishWord("Coffee")) {
                vocabularyRepository.saveAndFlush(new Vocabulary("Kaffee", "Coffee", "medium", false));
            }
            if (!vocabularyRepository.existsByEnglishWord("Friend")) {
                vocabularyRepository.saveAndFlush(new Vocabulary("Freund", "Friend", "medium", false));
            }
            if (!vocabularyRepository.existsByEnglishWord("Beautiful")) {
                vocabularyRepository.saveAndFlush(new Vocabulary("Schön", "Beautiful", "medium", false));
            }
            if (!vocabularyRepository.existsByEnglishWord("Quickly")) {
                vocabularyRepository.saveAndFlush(new Vocabulary("Schnell", "Quickly", "medium", false));
            }
            if (!vocabularyRepository.existsByEnglishWord("Important")) {
                vocabularyRepository.saveAndFlush(new Vocabulary("Wichtig", "Important", "medium", false));
            }
            if (!vocabularyRepository.existsByEnglishWord("Happy")) {
                vocabularyRepository.saveAndFlush(new Vocabulary("Glücklich", "Happy", "medium", false));
            }
            if (!vocabularyRepository.existsByEnglishWord("Book")) {
                vocabularyRepository.saveAndFlush(new Vocabulary("Buch", "Book", "medium", false));
            }
            if (!vocabularyRepository.existsByEnglishWord("Winter")) {
                vocabularyRepository.saveAndFlush(new Vocabulary("Winter", "Winter", "medium", false));
            }
            if (!vocabularyRepository.existsByEnglishWord("City")) {
                vocabularyRepository.saveAndFlush(new Vocabulary("Stadt", "City", "medium", false));
            }
            if (!vocabularyRepository.existsByEnglishWord("Light")) {
                vocabularyRepository.saveAndFlush(new Vocabulary("Licht", "Light", "medium", false));
            }
            if (!vocabularyRepository.existsByEnglishWord("Match")) {
                vocabularyRepository.saveAndFlush(new Vocabulary("Streichholz", "Match", "medium", false));
            }
            if (!vocabularyRepository.existsByEnglishWord("fast")) {
                vocabularyRepository.saveAndFlush(new Vocabulary("schnell", "fast", "medium", false));
            }
            if (!vocabularyRepository.existsByEnglishWord("right")) {
                vocabularyRepository.saveAndFlush(new Vocabulary("richtig", "right", "medium", false));
            }
            if (!vocabularyRepository.existsByEnglishWord("can")) {
                vocabularyRepository.saveAndFlush(new Vocabulary("können", "can", "medium", false));
            }
            if (!vocabularyRepository.existsByEnglishWord("Computer")) {
                vocabularyRepository.saveAndFlush(new Vocabulary("Computer", "Computer", "medium", false));
            }
            if (!vocabularyRepository.existsByEnglishWord("Programming")) {
                vocabularyRepository.saveAndFlush(new Vocabulary("Programmieren", "Programming", "medium", false));
            }
            if (!vocabularyRepository.existsByEnglishWord("University")) {
                vocabularyRepository.saveAndFlush(new Vocabulary("Universität", "University", "medium", false));
            }
            if (!vocabularyRepository.existsByEnglishWord("Language")) {
                vocabularyRepository.saveAndFlush(new Vocabulary("Sprache", "Language", "medium", false));
            }
            if (!vocabularyRepository.existsByEnglishWord("Knowledge")) {
                vocabularyRepository.saveAndFlush(new Vocabulary("Wissen", "Knowledge", "medium", false));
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
