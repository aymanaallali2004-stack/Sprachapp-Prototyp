package com.sep.sep_backend.streak;

import com.sep.sep_backend.achievements.AchievementService;
import com.sep.sep_backend.progress.Progress;
import com.sep.sep_backend.progress.ProgressRepository;
import com.sep.sep_backend.user.User;
import com.sep.sep_backend.user.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;

/**
 * Service-Klasse zur Verwaltung von Benutzer-Streaks.
 * Behandelt das Registrieren täglicher Aktivitäten, die Berechnung von Streaks
 * und die Vergabe von XP.
 */
@Service
public class StreakService {

    private final StreakRepository streakRepository;
    private final ProgressRepository progressRepository;
    private final AchievementService achievementService;
    private final UserRepository userRepository;

    public StreakService(StreakRepository streakRepository, ProgressRepository progressRepository,
            AchievementService achievementService, UserRepository userRepository) {
        this.streakRepository = streakRepository;
        this.progressRepository = progressRepository;
        this.achievementService = achievementService;
        this.userRepository = userRepository;
    }

    /**
     *
     * Wird aufgerufen, wenn der User seine tägliche Übung erledigt hat.
     * Zählt die Streak hoch oder setzt sie zurück, je nach letztem Aktivitätsdatum.
     *
     * @param userId
     * @return
     */
    @Transactional
    public Streak registerDailyActivity(Long userId) {
        LocalDate today = LocalDate.now();

        Streak streak = streakRepository.findFirstByUserId(userId)
                .orElseGet(() -> new Streak(userId, 0, 0, null));

        // Logik zum Aktualisieren der Streak basierend auf dem letzten Aktivitätsdatum
        LocalDate lastActiveDate = streak.getLastActiveDate();
        boolean streakIncreased = false;

        if (lastActiveDate == null) {
            // Erster Eintrag überhaupt
            streak.setCurrentStreak(1);
            streakIncreased = true;
        } else if (lastActiveDate.isEqual(today)) {
            // Heute schon geübt? Nichts tun, streak bleibt gleich.
            // (Optional: Activity Log update falls gewünscht)
        } else if (lastActiveDate.plusDays(1).isEqual(today)) {
            // Letztes Mal war gestern -> Streak erhöhen
            streak.setCurrentStreak(streak.getCurrentStreak() + 1);
            streakIncreased = true;
        } else {
            // Länger her als gestern -> Reset
            streak.setCurrentStreak(1);
            streakIncreased = true;
        }

        // Längste Streak aktualisieren
        if (streak.getCurrentStreak() > streak.getLongestStreak()) {
            streak.setLongestStreak(streak.getCurrentStreak());
        }

        streak.setLastActiveDate(today);

        // XP Belohnung falls Streak erhöht
        if (streakIncreased) {
            Progress progress = progressRepository.findByUserId(userId)
                    .orElseGet(() -> {
                        User user = userRepository.findById(userId)
                                .orElseThrow(() -> new RuntimeException("User not found with ID: " + userId));
                        Progress p = new Progress();
                        p.setUser(user);
                        p.setXp(0);
                        return p;
                    });

            // Basis XP pro Tag
            int xpToAdd = 10;

            // Bonus XP für jeden 7. Tag
            if (streak.getCurrentStreak() % 7 == 0) {
                xpToAdd += 50;
            }

            progress.setXp(progress.getXp() + xpToAdd);
            progressRepository.save(progress);
        }

        // Achievements prüfen
        achievementService.checkStreak(userId, streak.getCurrentStreak());

        // Speichern der aktualisierten Streak
        return streakRepository.save(streak);
    }

    /**
     * Gibt die aktuelle Streak eines Users zurück.
     * Falls noch nicht vorhanden, wird eine neue Streak mit 0 erstellt.
     */

    public Streak getStreakForUser(Long userId) {
        return streakRepository.findFirstByUserId(userId)
                .orElseGet(() -> streakRepository.save(new Streak(userId, 0, 0, null)));
    }
}
