package com.sep.sep_backend.user;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    // existsByUsername verwenden wir gleich im Service, um zu prüfen, ob der Benutzername schon vergeben ist.
    boolean existsByUsername(String username);

    // für das Login neu
    Optional<User> findByUsername(String username); // <--- neu

    // für die Rangliste: sortiert nach Level absteigend dann nach currentXp absteigend
    List<User> findAllByOrderByLevelDescCurrentXpDesc();
    List<User> findAllByOrderByLevelDescTotalXpDesc();
}
