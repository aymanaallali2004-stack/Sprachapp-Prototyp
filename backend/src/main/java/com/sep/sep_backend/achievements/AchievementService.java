package com.sep.sep_backend.achievements;

import com.sep.sep_backend.progress.Progress;
import com.sep.sep_backend.progress.ProgressRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class AchievementService {

    private final AchievementRepository achievementRepository;
    private final ProgressRepository progressRepository;

    public AchievementService(AchievementRepository achievementRepository, ProgressRepository progressRepository) {
        this.achievementRepository = achievementRepository;
        this.progressRepository = progressRepository;
    }

    public List<AchievementType> getUnlockedAchievements(Long userId) {
        return achievementRepository.findByUserId(userId).stream()
                .map(Achievement::getAchievementType)
                .collect(Collectors.toList());
    }

    public void checkStreak(Long userId, int currentStreak) {
        if (currentStreak >= 7) {
            unlock(userId, AchievementType.STREAK_7);
        }
    }

    public void checkVocab(Long userId, int wordsLearned) {
        if (wordsLearned >= 10) {
            unlock(userId, AchievementType.VOCAB_10);
        }
    }

    public void checkCourseCompletion(Long userId) {
        unlock(userId, AchievementType.COURSE_COMPLETED);
    }

    private void unlock(Long userId, AchievementType type) {
        if (achievementRepository.findByUserIdAndAchievementType(userId, type).isPresent()) {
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
