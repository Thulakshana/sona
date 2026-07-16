package org.example.sona.repository;

import org.example.sona.entity.Marketing;
import org.example.sona.entity.Users;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface MarketingRepository extends JpaRepository<Marketing,Integer> {
   // Optional<Marketing>findByEmail(String email);
    Optional<Marketing> findByUser(Users user);
}
