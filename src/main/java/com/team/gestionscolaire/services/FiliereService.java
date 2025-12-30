package com.team.gestionscolaire.services;

import com.team.gestionscolaire.entities.Cours;
import com.team.gestionscolaire.entities.Eleve;
import com.team.gestionscolaire.entities.Filiere;
import java.util.List;

public interface FiliereService {
    List<Filiere> getAllFilieres();
    Filiere getFiliereById(Long id);
    Filiere saveFiliere(Filiere filiere);
    void deleteFiliere(Long id);
    List<Eleve> getElevesByFiliere(Long filiereId);
    List<Cours> getCoursByFiliere(Long filiereId);
}