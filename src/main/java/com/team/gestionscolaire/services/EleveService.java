package com.team.gestionscolaire.services;

import com.team.gestionscolaire.entities.Eleve;

import java.util.List;

public interface EleveService {
    List<Eleve> getAllEleves();
    Eleve getEleveById(Long id);
    Eleve saveEleve(Eleve eleve, Long filiereId);
    void deleteEleve(Long id);
    Eleve addCoursToEleve(Long eleveId, Long coursId);
    Eleve removeCoursFromEleve(Long eleveId, Long coursId);
}
