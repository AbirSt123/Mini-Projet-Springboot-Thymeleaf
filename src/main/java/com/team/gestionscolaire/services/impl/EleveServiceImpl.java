package com.team.gestionscolaire.services.impl;


import com.team.gestionscolaire.entities.Cours;
import com.team.gestionscolaire.entities.DossierAdministratif;
import com.team.gestionscolaire.entities.Eleve;
import com.team.gestionscolaire.entities.Filiere;
import com.team.gestionscolaire.repositories.CoursRepository;
import com.team.gestionscolaire.repositories.EleveRepository;
import com.team.gestionscolaire.repositories.FiliereRepository;
import com.team.gestionscolaire.services.DossierAdministratifService;
import com.team.gestionscolaire.services.EleveService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;


@Service
@RequiredArgsConstructor
public class EleveServiceImpl implements EleveService {

    private final EleveRepository eleveRepository;
    private final FiliereRepository filiereRepository;
    private final CoursRepository coursRepository;
    private final DossierAdministratifService dossierService;

    @Override
    public List<Eleve> getAllEleves() {
        return eleveRepository.findAll();
    }

    @Override
    public Eleve getEleveById(Long id) {
        return eleveRepository.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public Eleve saveEleve(Eleve eleve, Long filiereId) {
        if (filiereId != null) {
            Filiere filiere = filiereRepository.findById(filiereId).orElse(null);
            eleve.setFiliere(filiere);
        }

        Eleve savedEleve = eleveRepository.save(eleve);

        if (savedEleve.getFiliere() != null) {
            DossierAdministratif dossier = dossierService.createDossierForEleve(
                    savedEleve.getFiliere(), savedEleve.getId());
            savedEleve.setDossier(dossier);
            eleveRepository.save(savedEleve);
        }

        return savedEleve;
    }

    @Override
    @Transactional
    public void deleteEleve(Long id) {
        eleveRepository.deleteById(id);
    }

    @Override
    @Transactional
    public Eleve addCoursToEleve(Long eleveId, Long coursId) {
        Eleve eleve = eleveRepository.findById(eleveId).orElse(null);
        Cours cours = coursRepository.findById(coursId).orElse(null);

        if (eleve != null && cours != null && !eleve.getCours().contains(cours)) {
            eleve.getCours().add(cours);
            return eleveRepository.save(eleve);
        }
        return eleve;
    }

    @Override
    @Transactional
    public Eleve removeCoursFromEleve(Long eleveId, Long coursId) {
        Eleve eleve = eleveRepository.findById(eleveId).orElse(null);
        Cours cours = coursRepository.findById(coursId).orElse(null);

        if (eleve != null && cours != null) {
            eleve.getCours().remove(cours);
            return eleveRepository.save(eleve);
        }
        return eleve;
    }
}
