package com.team.gestionscolaire.repositories;

import com.team.gestionscolaire.entities.Cours;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CoursRepository extends JpaRepository<Cours, Long> {
    List<Cours> findByFiliereId(Long filiereId);
    Cours findByCode(String code);
}


