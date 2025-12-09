package com.sep.sep_backend.progress;

import com.sep.sep_backend.streak.Streak;
import com.sep.sep_backend.streak.StreakRepository;
import com.sep.sep_backend.user.User;
import com.sep.sep_backend.user.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class ProgressService {

    private final UserRepository userRepository;
    private final StreakRepository streakRepository;

    public ProgressService(UserRepository userRepository,
                           StreakRepository streakRepository) {
        this.userRepository = userRepository;
        this.streakRepository = streakRepository;
    }

    public ProgressDto getProgressForUser(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() ->
                        new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));

        Streak streak = streakRepository.findByUserId(userId)
                .orElse(null);

        int currentStreak = streak != null ? streak.getCurrentStreak() : 0;
        int longestStreak = streak != null ? streak.getLongestStreak() : 0;

        return new ProgressDto(
                user.getOverallProgressPercent(),
                user.getLessonsCompleted(),
                user.getWordsLearned(),
                currentStreak,
                longestStreak,
                user.getXp()
        );
    }
}
