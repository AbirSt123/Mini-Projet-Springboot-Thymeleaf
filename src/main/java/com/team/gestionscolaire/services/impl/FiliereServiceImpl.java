package com.team.gestionscolaire.services.impl;

import com.team.gestionscolaire.entities.Cours;
import com.team.gestionscolaire.entities.Eleve;
import com.team.gestionscolaire.entities.Filiere;
import com.team.gestionscolaire.repositories.CoursRepository;
import com.team.gestionscolaire.repositories.EleveRepository;
import com.team.gestionscolaire.repositories.FiliereRepository;
import com.team.gestionscolaire.services.FiliereService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class FiliereServiceImpl implements FiliereService {

    private final FiliereRepository filiereRepository;
    private final EleveRepository eleveRepository;
    private final CoursRepository coursRepository;

    @Override
    public List<Filiere> getAllFilieres() {
        return filiereRepository.findAll();
    }

    @Override
    public Filiere getFiliereById(Long id) {
        return filiereRepository.findById(id).orElse(null);
    }

    @Override
    public Filiere saveFiliere(Filiere filiere) {
        return filiereRepository.save(filiere);
    }

    @Override
    public void deleteFiliere(Long id) {
        filiereRepository.deleteById(id);
    }

    @Override
    public List<Eleve> getElevesByFiliere(Long filiereId) {
        return eleveRepository.findByFiliereId(filiereId);
    }

    @Override
    public List<Cours> getCoursByFiliere(Long filiereId) {
        return coursRepository.findByFiliereId(filiereId);
    }
}