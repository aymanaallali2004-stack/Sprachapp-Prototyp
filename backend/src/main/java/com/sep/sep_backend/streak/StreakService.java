package com.sep.sep_backend.streak;

import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class StreakService {

    private final StreakRepository streakRepository;

    public StreakService(StreakRepository streakRepository) {
        this.streakRepository = streakRepository;
    }

    /**
     *
     * Wird aufgerufen, wenn der User seine tägliche Übung erledigt hat.
     * Zählt die Streak hoch oder setzt sie zurück, je nach letztem Aktivitätsdatum.
     *
     * @param userId
     * @return
     */
    public Streak registerDailyActivity(Long userId) {
        LocalDate today = LocalDate.now();

        Streak streak = streakRepository.findByUserId(userId)
                .orElseGet(() -> new Streak(userId, 0, 0, null));

        // Logik zum Aktualisieren der Streak basierend auf dem letzten Aktivitätsdatum
        // (z.B. wenn gestern aktiv, dann currentStreak++, sonst reset)
        LocalDate lastActiveDate = streak.getLastActiveDate();

        // Gestern aktiv?
        if (lastActiveDate.plusDays(1).isEqual(today)) {
            streak.setCurrentStreak(streak.getCurrentStreak() + 1);
        } else {
            streak.setCurrentStreak(1);
        }

        // Längste Streak erhalten?
        if (streak.getCurrentStreak() > streak.getLongestStreak()) {
            streak.setLongestStreak(streak.getCurrentStreak());
        }

        streak.setLastActiveDate(today);
        // Speichern der aktualisierten Streak
        return streakRepository.save(streak);
    }

    /**
     * Gibt die aktuelle Streak eines Users zurück.
     * Falls noch nicht vorhanden, wird eine neue Streak mit 0 erstellt.
     */

    public Streak getStreakForUser(Long userId) {
        return streakRepository.findByUserId(userId)
                .orElseGet(() -> streakRepository.save(new Streak(userId, 0, 0, null)));
    }
}
