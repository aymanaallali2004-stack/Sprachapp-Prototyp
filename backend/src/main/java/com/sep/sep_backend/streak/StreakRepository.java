package com.sep.sep_backend.streak;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Repository interface for accessing {@link Streak} entities.
 */
@Repository
public interface StreakRepository extends JpaRepository<Streak, Long> {

    Optional<Streak> findFirstByUserId(Long userId);
}
