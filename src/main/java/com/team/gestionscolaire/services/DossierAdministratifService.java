package com.team.gestionscolaire.services;

import com.team.gestionscolaire.entities.DossierAdministratif;
import com.team.gestionscolaire.entities.Filiere;



public interface DossierAdministratifService {
    DossierAdministratif createDossierForEleve(Filiere filiere, Long eleveId);


}
