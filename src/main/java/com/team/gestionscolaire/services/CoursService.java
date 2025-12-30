package com.team.gestionscolaire.services;

import com.team.gestionscolaire.entities.Cours;

import java.util.List;

public interface CoursService {
    List<Cours> getAllCours();
    Cours getCoursById(Long id);
    Cours saveCours(Cours cours, Long filiereId);
    void deleteCours(Long id);
}
