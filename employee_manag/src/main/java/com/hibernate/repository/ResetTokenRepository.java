package com.hibernate.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import com.hibernate.model.ResetToken;

@Repository
public interface ResetTokenRepository extends JpaRepository<ResetToken, Long> {
    
    @Query("select r from ResetToken r where r.token = ?1")
    ResetToken findByTokenCustom(String token);

    Optional<ResetToken> findByToken(String token);

    Optional<ResetToken> findByEmail(String email);

    void deleteByToken(String token);
}