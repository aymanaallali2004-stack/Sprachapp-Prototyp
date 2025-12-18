package com.sep.sep_backend.achievements;

import com.sep.sep_backend.progress.Progress;
import com.sep.sep_backend.progress.ProgressRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class AchievementServiceTest {

    @Mock
    private AchievementRepository achievementRepository;

    @Mock
    private ProgressRepository progressRepository;

    @InjectMocks
    private AchievementService achievementService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testCheckStreak_Unlock() {
        Long userId = 1L;
        // Mock: Achievement noch nicht vorhanden
        when(achievementRepository.findByUserIdAndAchievementType(userId, AchievementType.STREAK_7))
                .thenReturn(Optional.empty());

        // Mock: User hat Progress (für XP)
        Progress progress = new Progress();
        progress.setXp(0);
        when(progressRepository.findByUserId(userId)).thenReturn(Optional.of(progress));

        // Act: 7 Tage Streak erreicht
        achievementService.checkStreak(userId, 7);

        // Assert:
        // 1. Achievement muss gespeichert werden
        verify(achievementRepository, times(1)).save(any(Achievement.class));
        // 2. XP müssen erhöht werden (STREAK_7 gibt 100 XP)
        verify(progressRepository, times(1)).save(progress);
        assert (progress.getXp() == 100);
    }

    @Test
    void testCheckStreak_NoUnlock() {
        Long userId = 1L;
        // Act: Nur 5 Tage Streak
        achievementService.checkStreak(userId, 5);

        // Assert: Nichts passiert
        verify(achievementRepository, never()).save(any());
        verify(progressRepository, never()).save(any());
    }

    @Test
    void testCheckStreak_AlreadyUnlocked() {
        Long userId = 1L;
        // Mock: Bereits vorhanden
        when(achievementRepository.findByUserIdAndAchievementType(userId, AchievementType.STREAK_7))
                .thenReturn(Optional.of(new Achievement()));

        achievementService.checkStreak(userId, 10); // Länger als 7, sollte egal sein

        // Assert: Kein neues Save, keine XP
        verify(achievementRepository, never()).save(any());
        verify(progressRepository, never()).save(any());
    }

    @Test
    void testCheckVocab_Unlock() {
        Long userId = 1L;
        when(achievementRepository.findByUserIdAndAchievementType(userId, AchievementType.VOCAB_10))
                .thenReturn(Optional.empty());

        Progress progress = new Progress();
        progress.setXp(50);
        when(progressRepository.findByUserId(userId)).thenReturn(Optional.of(progress));

        achievementService.checkVocab(userId, 10);

        verify(achievementRepository).save(any(Achievement.class));
        // VOCAB_10 gibt 50 XP -> 50 + 50 = 100
        verify(progressRepository).save(progress);
        assert (progress.getXp() == 100);
    }
}
