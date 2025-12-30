package com.team.gestionscolaire.services.impl;

import com.team.gestionscolaire.entities.Cours;
import com.team.gestionscolaire.entities.Filiere;
import com.team.gestionscolaire.repositories.CoursRepository;
import com.team.gestionscolaire.repositories.FiliereRepository;
import com.team.gestionscolaire.services.CoursService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CoursServiceImpl implements CoursService {

    private final CoursRepository coursRepository;
    private final FiliereRepository filiereRepository;

    @Override
    public List<Cours> getAllCours() {
        return coursRepository.findAll();
    }

    @Override
    public Cours getCoursById(Long id) {
        return coursRepository.findById(id).orElse(null);
    }

    @Override
    public Cours saveCours(Cours cours, Long filiereId) {
        if (filiereId != null) {
            Filiere filiere = filiereRepository.findById(filiereId).orElse(null);
            cours.setFiliere(filiere);
        }
        return coursRepository.save(cours);
    }

    @Override
    public void deleteCours(Long id) {
        coursRepository.deleteById(id);
    }
}