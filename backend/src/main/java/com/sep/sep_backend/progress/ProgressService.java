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
        private final com.sep.sep_backend.vocabulary.VocabularyRepository vocabularyRepository;

        public ProgressService(UserRepository userRepository,
                        StreakRepository streakRepository,
                        ProgressRepository progressRepository, UserVocabularyRepository userVocabularyRepository,
                        AchievementService achievementService,
                        com.sep.sep_backend.vocabulary.VocabularyRepository vocabularyRepository) {
                this.userRepository = userRepository;
                this.streakRepository = streakRepository;
                this.progressRepository = progressRepository;
                this.userVocabularyRepository = userVocabularyRepository;
                this.achievementService = achievementService;
                this.vocabularyRepository = vocabularyRepository;
        }

        public ProgressDto getProgressForUser(Long userId) {
                User user = userRepository.findById(userId)
                                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));

                // Recalculate progress to ensure it's up to date
                recalculateProgress(userId);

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

        private void recalculateProgress(Long userId) {
                Progress progress = progressRepository.findByUserId(userId)
                                .orElseGet(() -> {
                                        Progress p = new Progress();
                                        User user = userRepository.findById(userId).orElseThrow();
                                        p.setUser(user);
                                        p.setXp(0);
                                        p.setWordsLearned(0);
                                        return progressRepository.save(p);
                                });

                long learnedCount = userVocabularyRepository.countByUserIdAndLearned(userId, true);
                long totalCount = vocabularyRepository.count();

                System.out.println("DEBUG PROGRESS: User " + userId + " Learned: " + learnedCount + " Total: "
                                + totalCount);

                int percentage = 0;
                if (totalCount > 0) {
                        percentage = (int) Math.round((learnedCount * 100.0) / totalCount);
                        if (learnedCount > 0 && percentage == 0) {
                                percentage = 1;
                        }
                        System.out.println("DEBUG PROGRESS: Calc Percentage: " + percentage);
                } else {
                        System.out.println("DEBUG PROGRESS: Total count is 0!");
                }

                progress.setWordsLearned((int) learnedCount);
                progress.setOverallProgressPercent(percentage);
                progressRepository.save(progress);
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

        // Wird vielleicht noch benutzt. Diese Methode nimmt eine userId vom Typ Long
        // entgegen,
        // um die Anzahl an gelernten Wörter eines Users
        // auf den aktuellsten Stand zu bringen und in die Datenbank abzuspeichern.
        public void updateLearnedWords(Long userId) {
                Progress progress = progressRepository.findByUserId(userId)
                                .orElseThrow(() -> new RuntimeException("Progress nicht gefunden"));

                long actualLearnedWords = userVocabularyRepository.countByUserIdAndLearned(userId, true);

                progress.setWordsLearned((int) actualLearnedWords);
                progressRepository.save(progress);
        }

        public long learnedWordsDisplay(Long userId) {
                return userVocabularyRepository.countByUserIdAndLearned(userId, true);
        }
}
