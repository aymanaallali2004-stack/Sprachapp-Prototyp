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

                // Calculate transient percentages for DTO
                long totalCount = vocabularyRepository.count();
                long learnedEnglish = userVocabularyRepository.countByUserIdAndLearnedAndLanguage(userId, true,
                                "English");
                long learnedFrench = userVocabularyRepository.countByUserIdAndLearnedAndLanguage(userId, true,
                                "French");

                int engPercentage = 0;
                int frPercentage = 0;
                if (totalCount > 0) {
                        engPercentage = (int) Math.round((learnedEnglish * 100.0) / totalCount);
                        if (learnedEnglish > 0 && engPercentage == 0)
                                engPercentage = 1;

                        frPercentage = (int) Math.round((learnedFrench * 100.0) / totalCount);
                        if (learnedFrench > 0 && frPercentage == 0)
                                frPercentage = 1;
                }

                return new ProgressDto(
                                progress.getOverallProgressPercent(),
                                progress.getLessonsCompleted(),
                                progress.getWordsLearned(),
                                currentStreak,
                                longestStreak,
                                progress.getXp(),
                                user.getFirstName(),
                                user.getLastName(),
                                engPercentage,
                                frPercentage);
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

                // Calc separate counts (assuming we track language now)
                long learnedEnglish = userVocabularyRepository.countByUserIdAndLearnedAndLanguage(userId, true,
                                "English");
                long learnedFrench = userVocabularyRepository.countByUserIdAndLearnedAndLanguage(userId, true,
                                "French");

                System.out.println("DEBUG PROGRESS: User " + userId + " Learned: " + learnedCount + " (Eng: "
                                + learnedEnglish + ", Fr: " + learnedFrench + ") Total: " + totalCount);

                int percentage = 0;
                int engPercentage = 0;
                int frPercentage = 0;

                if (totalCount > 0) {
                        // Overall Progress: Denominator must be Total Vocab * Number of Languages (2)
                        // because learnedCount includes both.
                        long overallTotal = totalCount * 2;
                        percentage = (int) Math.round((learnedCount * 100.0) / overallTotal);
                        if (learnedCount > 0 && percentage == 0)
                                percentage = 1;

                        engPercentage = (int) Math.round((learnedEnglish * 100.0) / totalCount);
                        if (learnedEnglish > 0 && engPercentage == 0)
                                engPercentage = 1;

                        frPercentage = (int) Math.round((learnedFrench * 100.0) / totalCount);
                        if (learnedFrench > 0 && frPercentage == 0)
                                frPercentage = 1;

                        System.out.println("DEBUG PROGRESS: Calc %: " + percentage + ", Eng: " + engPercentage
                                        + ", Fr: " + frPercentage);
                } else {
                        System.out.println("DEBUG PROGRESS: Total count is 0!");
                }

                progress.setWordsLearned((int) learnedCount);
                progress.setOverallProgressPercent(percentage);
                // We don't store separate % in Entity yet, just return in DTO.
                // But wait, getProgressForUser calls this then returns DTO from Entity.
                // We need to return these values.
                // Since Entity doesn't have them, we must calc them in getProgressForUser too
                // or pass them transiently?
                // Actually getProgressForUser constructs DTO.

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
