package com.example.jaxerTP.repositories;

import com.example.jaxerTP.entities.Compte;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CompteRepository extends JpaRepository<Compte, Long> {
}
