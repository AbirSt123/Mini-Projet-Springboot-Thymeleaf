package com.team.gestionscolaire.repositories;

import com.team.gestionscolaire.entities.Eleve;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EleveRepository extends JpaRepository<Eleve, Long> {
    List<Eleve> findByFiliereId(Long filiereId);
    List<Eleve> findByCoursId(Long coursId);
}


