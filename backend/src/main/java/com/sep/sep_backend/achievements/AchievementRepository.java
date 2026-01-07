package com.sep.sep_backend.achievements;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AchievementRepository extends JpaRepository<Achievement, Long> {
    List<Achievement> findByUserId(Long userId);

    Optional<Achievement> findFirstByUserIdAndAchievementType(Long userId, AchievementType achievementType);
}
