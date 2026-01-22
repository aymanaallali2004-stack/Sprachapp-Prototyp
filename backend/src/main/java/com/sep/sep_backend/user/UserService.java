package com.sep.sep_backend.user;

import com.sep.sep_backend.course.Course;
import com.sep.sep_backend.course.CourseRepository;
import com.sep.sep_backend.userVocabulary.UserVocabulary;
import com.sep.sep_backend.visitedCourse.VisitedCourse;
import com.sep.sep_backend.visitedCourse.VisitedCourseRepository;
import com.sep.sep_backend.vocabulary.Vocabulary;
import org.springframework.stereotype.Service;
import com.sep.sep_backend.userVocabulary.UserVocabularyRepository;
import com.sep.sep_backend.vocabulary.VocabularyRepository;

import java.util.List;
import java.util.stream.Collectors;
import com.sep.sep_backend.leaderboard.LeaderboardDTO;

import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class UserService {
    private final UserRepository userRepository;
    private final VocabularyRepository vocabularyRepository;
    private final UserVocabularyRepository userVocabularyRepository;
    private final CourseRepository courseRepository;
    private final VisitedCourseRepository visitedCourseRepository;

    public UserService(UserRepository userRepository,
                       VocabularyRepository vocabularyRepository,
                       UserVocabularyRepository userVocabularyRepository, CourseRepository courseRepository, VisitedCourseRepository visitedCourseRepository) {

        this.userRepository = userRepository;
        this.vocabularyRepository = vocabularyRepository;
        this.userVocabularyRepository = userVocabularyRepository;
        this.courseRepository = courseRepository;
        this.visitedCourseRepository = visitedCourseRepository;
    }

    public User register(RegisterRequest request) {
        // 1. Username prüfen
        if (userRepository.existsByUsername(request.getUsername())) {
            throw new IllegalArgumentException("Der Benutzername ist bereits vergeben.");
        }

        // 2. Passwort prüfen (Länge etc.)
        if (request.getPassword() == null || request.getPassword().length() < 8) {
            throw new IllegalArgumentException("Das Passwort muss mindestens 8 Zeichen lang sein.");
        }

        // 3. User-Objekt bauen
        User user = new User();
        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());
        user.setUsername(request.getUsername());

        // später Passwort nicht im Klartext speichern → BCrypt verwenden
        user.setPasswordHash(request.getPassword());

        User savedUser = userRepository.save(user);

        // Für jeden User/Nutzer bei der Registrierung wird er automatisch mit der
        // UserVocabularyEntity verbunden
        // und erhält Zugriff auf seine eigenen Vokabeln.
        List<Vocabulary> Vocabularies = vocabularyRepository.findVocabularyByDifficulty("easy");

        for (Vocabulary vocs : Vocabularies) {
            UserVocabulary userVocabulary = new UserVocabulary();
            userVocabulary.setUser(savedUser);
            userVocabulary.setVocabulary(vocs);
            userVocabulary.setLearned(false);
            userVocabularyRepository.save(userVocabulary);
        }


        List<Course> Courses = courseRepository.findAll();
        for (Course course : Courses) {
            VisitedCourse visitedCourse = new VisitedCourse();
            visitedCourse.setCourse(course);
            visitedCourse.setUser(savedUser);
            visitedCourse.setCompleted(false);
            visitedCourseRepository.save(visitedCourse);
        }

        // 4. Speichern
        return savedUser;
    }

    // für Login
    public User authenticate(LoginRequest request) {
        return userRepository.findByUsername(request.getUsername())
                .filter(u -> u.getPasswordHash() != null && u.getPasswordHash().equals(request.getPassword())) // später
                                                                                                               // ersetzen
                                                                                                               // durch
                                                                                                               // BCrypt
                .orElseThrow(() -> new IllegalArgumentException("Ungültiger Benutzername oder Passwort."));
    }

    // hilfs Methode um Username sofort zu prüfen
    public boolean existsUsername(String username) {
        return userRepository.existsByUsername(username);
    }

    public User getById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("User nicht gefunden"));
    }

    public User save(User user) {
        return userRepository.save(user);
    }

    @Transactional(readOnly = true)
    public List<LeaderboardDTO> getLeaderboard() {
        return userRepository.findAllByOrderByLevelDescCurrentXpDesc().stream()
                .map(user -> new LeaderboardDTO(
                        user.getId(),
                        user.getUsername(),
                        user.getLevel(),
                        user.getCurrentXp()))
                .collect(Collectors.toList());
    }

    /**
     * Diese Methode erstellt einen userVocabulary-Eintrag.
     * Also sie setzt jede Vokabel initial auf nicht gelernt.
     * Diese Methode ist explizit für die Generierung von Dummy-Daten gedacht.
     * @param user user --erstellter User
     */
    public void createUserVocabularyEntry(User user) {
        List<Vocabulary> vocabularies = vocabularyRepository.findAll();
        UserVocabulary userVocabulary = new UserVocabulary();
        for(Vocabulary vocabulary: vocabularies) {
            userVocabulary.setUser(user);
            userVocabulary.setUserVocabularyId(vocabulary.getVocabularyId());
            userVocabulary.setLearned(false);
        }
        userVocabularyRepository.save(userVocabulary);
    }
}
