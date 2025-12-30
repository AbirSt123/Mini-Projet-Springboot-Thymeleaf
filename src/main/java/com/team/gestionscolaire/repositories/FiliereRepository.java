package com.team.gestionscolaire.repositories;

import com.team.gestionscolaire.entities.Filiere;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FiliereRepository extends JpaRepository<Filiere, Long> {
    Filiere findByCode(String code);
}
