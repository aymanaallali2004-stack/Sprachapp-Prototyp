package com.sep.sep_backend.user;

import org.springframework.data.jpa.repository.JpaRepository;

// Repository für AuthToken → Tokens werden in PostgreSQL gespeichert
public interface AuthTokenRepository extends JpaRepository<AuthToken, String> {
    // String ist die Token-Value (Primary Key)
}
