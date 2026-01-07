package com.sep.sep_backend.achievements;

import com.sep.sep_backend.progress.Progress;
import com.sep.sep_backend.progress.ProgressRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Service-Klasse zur Verwaltung von Benutzer-Achievements.
 * Behandelt die Prüfung von Bedingungen zum Freischalten und Vergeben von
 * Achievements.
 */
@Service
public class AchievementService {

    private final AchievementRepository achievementRepository;
    private final ProgressRepository progressRepository;

    public AchievementService(AchievementRepository achievementRepository, ProgressRepository progressRepository) {
        this.achievementRepository = achievementRepository;
        this.progressRepository = progressRepository;
    }

    /**
     * Ruft alle freigeschalteten Achievements für einen bestimmten Benutzer ab.
     *
     * @param userId Die ID des Benutzers.
     * @return Eine Liste von {@link AchievementType}, die die freigeschalteten
     *         Achievements repräsentieren.
     */
    public List<AchievementType> getUnlockedAchievements(Long userId) {
        return achievementRepository.findByUserId(userId).stream()
                .map(Achievement::getAchievementType)
                .collect(Collectors.toList());
    }

    /**
     * Prüft, ob der aktuelle Streak für ein Achievement qualifiziert ist.
     * Schaltet {@link AchievementType#STREAK_7} frei, wenn der Streak 7 oder mehr
     * beträgt.
     *
     * @param userId        Die ID des Benutzers.
     * @param currentStreak Die aktuelle Streak-Anzahl in Tagen.
     */
    public void checkStreak(Long userId, int currentStreak) {
        if (currentStreak >= 7) {
            unlock(userId, AchievementType.STREAK_7);
        }
    }

    /**
     * Prüft, ob der Lernfortschritt bei Vokabeln für ein Achievement qualifiziert
     * ist.
     * Schaltet {@link AchievementType#VOCAB_10} frei, wenn 10 oder mehr Wörter
     * gelernt wurden.
     *
     * @param userId       Die ID des Benutzers.
     * @param wordsLearned Die Anzahl der gelernten Wörter.
     */
    public void checkVocab(Long userId, int wordsLearned) {
        if (wordsLearned >= 10) {
            unlock(userId, AchievementType.VOCAB_10);
        }
    }

    /**
     * Prüft, ob der Abschluss eines Kurses für ein Achievement qualifiziert ist.
     * Schaltet {@link AchievementType#COURSE_COMPLETED} frei.
     *
     * @param userId Die ID des Benutzers.
     */
    public void checkCourseCompletion(Long userId) {
        unlock(userId, AchievementType.COURSE_COMPLETED);
    }

    /**
     * Interne Methode zum Freischalten eines spezifischen Achievements für einen
     * Benutzer.
     * Prüft, ob das Achievement bereits freigeschaltet ist, um Duplikate zu
     * vermeiden.
     * Falls neu, wird das Achievement gespeichert und XP an den Benutzer vergeben.
     *
     * @param userId Die ID des Benutzers.
     * @param type   Der {@link AchievementType}, der freigeschaltet werden soll.
     */
    private void unlock(Long userId, AchievementType type) {
        if (achievementRepository.findFirstByUserIdAndAchievementType(userId, type).isPresent()) {
            return; // Bereits freigeschaltet
        }

        Achievement achievement = new Achievement(userId, type);
        achievementRepository.save(achievement);

        // XP Reward
        Progress progress = progressRepository.findByUserId(userId).orElse(null);
        if (progress != null) {
            progress.setXp(progress.getXp() + type.getXpReward());
            progressRepository.save(progress);
        }
    }
}
