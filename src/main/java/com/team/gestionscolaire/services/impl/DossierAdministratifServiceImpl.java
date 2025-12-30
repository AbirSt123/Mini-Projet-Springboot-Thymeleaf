package com.team.gestionscolaire.services.impl;

import com.team.gestionscolaire.entities.DossierAdministratif;
import com.team.gestionscolaire.entities.Filiere;
import com.team.gestionscolaire.repositories.DossierAdministratifRepository;
import com.team.gestionscolaire.services.DossierAdministratifService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.LocalDate;


@Service
@RequiredArgsConstructor
public class DossierAdministratifServiceImpl implements DossierAdministratifService {
    private final DossierAdministratifRepository dossierRepository;

    @Value("${app.current-year}")
    private int currentYear;


    @Override
    public DossierAdministratif createDossierForEleve(Filiere filiere, Long eleveId) {
        DossierAdministratif dossier = new DossierAdministratif();
        dossier.setDateCreation(LocalDate.now());

        // FILIERE-ANNEE-ID
        String numeroInscription = filiere.getCode() + "-" + currentYear + "-" + eleveId;
        dossier.setNumeroInscription(numeroInscription);

        return dossierRepository.save(dossier);
    }
}
