package com.sep.sep_backend.streak;

import com.sep.sep_backend.achievements.AchievementService;
import com.sep.sep_backend.progress.ProgressRepository;
import com.sep.sep_backend.user.User;
import com.sep.sep_backend.user.UserRepository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class StreakServiceTest {

    @Mock
    private StreakRepository streakRepository;

    @Mock
    private ProgressRepository progressRepository;

    @Mock
    private AchievementService achievementService;

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private StreakService streakService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        when(userRepository.findById(anyLong())).thenReturn(Optional.of(new User()));
    }

    @Test
    void testRegisterDailyActivity_NewUser() {
        Long userId = 1L;
        when(streakRepository.findFirstByUserId(userId)).thenReturn(Optional.empty());
        when(progressRepository.findByUserId(userId)).thenReturn(Optional.empty());
        when(streakRepository.save(any(Streak.class))).thenAnswer(i -> (Streak) i.getArguments()[0]);

        Streak result = streakService.registerDailyActivity(userId);

        assertEquals(1, result.getCurrentStreak());
        assertEquals(1, result.getLongestStreak());
        assertEquals(LocalDate.now(), result.getLastActiveDate());
        verify(achievementService).checkStreak(userId, 1);
    }

    @Test
    void testRegisterDailyActivity_StreakContinue() {
        Long userId = 1L;
        LocalDate yesterday = LocalDate.now().minusDays(1);
        Streak existing = new Streak(userId, 5, 10, yesterday);

        when(streakRepository.findFirstByUserId(userId)).thenReturn(Optional.of(existing));
        when(progressRepository.findByUserId(userId)).thenReturn(Optional.empty());
        when(streakRepository.save(any(Streak.class))).thenAnswer(i -> (Streak) i.getArguments()[0]);

        Streak result = streakService.registerDailyActivity(userId);

        assertEquals(6, result.getCurrentStreak());
        assertEquals(10, result.getLongestStreak()); // Not beat high score yet
        assertEquals(LocalDate.now(), result.getLastActiveDate());
        verify(achievementService).checkStreak(userId, 6);
    }

    @Test
    void testRegisterDailyActivity_SameDay_NoChange() {
        Long userId = 1L;
        LocalDate today = LocalDate.now();
        Streak existing = new Streak(userId, 5, 10, today);

        when(streakRepository.findFirstByUserId(userId)).thenReturn(Optional.of(existing));
        when(streakRepository.save(any(Streak.class))).thenAnswer(i -> (Streak) i.getArguments()[0]);

        Streak result = streakService.registerDailyActivity(userId);

        assertEquals(5, result.getCurrentStreak()); // Should NOT increase
        assertEquals(10, result.getLongestStreak());
        assertEquals(LocalDate.now(), result.getLastActiveDate());
        verify(achievementService).checkStreak(userId, 5);
    }

    @Test
    void testRegisterDailyActivity_Reset() {
        Long userId = 1L;
        LocalDate twoDaysAgo = LocalDate.now().minusDays(2);
        Streak existing = new Streak(userId, 5, 10, twoDaysAgo);

        when(streakRepository.findFirstByUserId(userId)).thenReturn(Optional.of(existing));
        when(streakRepository.save(any(Streak.class))).thenAnswer(i -> (Streak) i.getArguments()[0]);

        Streak result = streakService.registerDailyActivity(userId);

        assertEquals(1, result.getCurrentStreak()); // Reset to 1
        assertEquals(10, result.getLongestStreak());
        assertEquals(LocalDate.now(), result.getLastActiveDate());
        verify(achievementService).checkStreak(userId, 1);
    }

    @Test
    void testRegisterDailyActivity_NewLongestStreak() {
        Long userId = 1L;
        LocalDate yesterday = LocalDate.now().minusDays(1);
        Streak existing = new Streak(userId, 10, 10, yesterday);

        when(streakRepository.findFirstByUserId(userId)).thenReturn(Optional.of(existing));
        when(progressRepository.findByUserId(userId)).thenReturn(Optional.empty());
        when(streakRepository.save(any(Streak.class))).thenAnswer(i -> i.getArguments()[0]);

        Streak result = streakService.registerDailyActivity(userId);

        assertEquals(11, result.getCurrentStreak());
        assertEquals(11, result.getLongestStreak()); // New record
        assertEquals(LocalDate.now(), result.getLastActiveDate());
        verify(achievementService).checkStreak(userId, 11);
    }
}
