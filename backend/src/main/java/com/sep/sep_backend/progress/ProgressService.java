package com.sep.sep_backend.progress;

import com.sep.sep_backend.achievements.AchievementService;
import com.sep.sep_backend.streak.Streak;
import com.sep.sep_backend.streak.StreakRepository;
import com.sep.sep_backend.user.User;
import com.sep.sep_backend.user.UserRepository;
import com.sep.sep_backend.userVocabulary.UserVocabularyRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

/**
 * Service-Klasse zur Verwaltung des Benutzerfortschritts.
 * Behandelt das Abrufen und Berechnen von Fortschrittsstatistiken.
 */
@Service
public class ProgressService {

        private final UserRepository userRepository;
        private final StreakRepository streakRepository;
        private final ProgressRepository progressRepository;
        private final AchievementService achievementService;

        private final UserVocabularyRepository userVocabularyRepository;

        public ProgressService(UserRepository userRepository,
                               StreakRepository streakRepository,
                               ProgressRepository progressRepository, UserVocabularyRepository userVocabularyRepository,
                               AchievementService achievementService) {
                this.userRepository = userRepository;
                this.streakRepository = streakRepository;
                this.progressRepository = progressRepository;
            this.userVocabularyRepository = userVocabularyRepository;
                this.achievementService = achievementService;
        }

        public ProgressDto getProgressForUser(Long userId) {
                User user = userRepository.findById(userId)
                                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));

                Streak streak = streakRepository.findFirstByUserId(userId)
                                .orElse(null);

                Progress progress = progressRepository.findByUserId(userId)
                                .orElse(new Progress()); // Standardmäßig leerer Fortschritt, falls nicht gefunden

                int currentStreak = streak != null ? streak.getCurrentStreak() : 0;
                int longestStreak = streak != null ? streak.getLongestStreak() : 0;

                return new ProgressDto(
                                progress.getOverallProgressPercent(),
                                progress.getLessonsCompleted(),
                                progress.getWordsLearned(),
                                currentStreak,
                                longestStreak,
                                progress.getXp(),
                                user.getFirstName(),
                                user.getLastName());
        }

        public void incrementWordsLearned(Long userId) {
                Progress progress = progressRepository.findByUserId(userId)
                                .orElseGet(() -> {
                                        Progress p = new Progress();
                                        User user = userRepository.findById(userId).orElseThrow();
                                        p.setUser(user);
                                        p.setXp(0);
                                        p.setWordsLearned(0);
                                        return p;
                                });

                progress.setWordsLearned(progress.getWordsLearned() + 1);
                progressRepository.save(progress);

                achievementService.checkVocab(userId, progress.getWordsLearned());
        }

        // Wird vielleicht noch benutzt. Diese Methode nimmt eine userId vom Typ Long entgegen,
        // um die Anzahl an gelernten Wörter eines Users
        // auf den aktuellsten Stand zu bringen und in die Datenbank abzuspeichern.
        public void updateLearnedWords(Long userId) {
                Progress progress = progressRepository.findByUserId(userId)
                        .orElseThrow(() -> new RuntimeException("Progress nicht gefunden"));

                long actualLearnedWords =
                        userVocabularyRepository.countByUserIdAndLearned(userId, true);

                progress.setWordsLearned((int) actualLearnedWords);
                progressRepository.save(progress);
        }

        public long learnedWordsDisplay(Long userId) {
                return userVocabularyRepository.countByUserIdAndLearned(userId, true);
        }
}
