package com.sep.sep_backend.user;

import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
    // existsByUsername verwenden wir gleich im Service, um zu prüfen, ob der Benutzername schon vergeben ist.
    boolean existsByUsername(String username);

}
