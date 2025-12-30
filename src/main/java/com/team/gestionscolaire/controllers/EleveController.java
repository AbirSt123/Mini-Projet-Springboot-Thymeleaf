package com.team.gestionscolaire.controllers;

import com.team.gestionscolaire.entities.Cours;
import com.team.gestionscolaire.entities.Eleve;
import com.team.gestionscolaire.entities.Filiere;
import com.team.gestionscolaire.services.EleveService;
import com.team.gestionscolaire.services.FiliereService;
import com.team.gestionscolaire.services.CoursService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Controller
@RequestMapping("/eleves")
public class EleveController {

    private final EleveService eleveService;
    private final FiliereService filiereService;
    private final CoursService coursService;

    public EleveController(EleveService eleveService,
                           FiliereService filiereService,
                           CoursService coursService) {
        this.eleveService = eleveService;
        this.filiereService = filiereService;
        this.coursService = coursService;
    }

    @GetMapping
    public String listEleves(Model model) {
        List<Eleve> eleves = eleveService.getAllEleves();
        model.addAttribute("eleves", eleves);
        model.addAttribute("title", "Liste des Élèves");
        return "eleves/list";
    }

    @GetMapping("/{id}")
    public String viewEleve(@PathVariable Long id, Model model) {
        Eleve eleve = eleveService.getEleveById(id);
        List<Cours> allCours = coursService.getAllCours();
        model.addAttribute("eleve", eleve);
        model.addAttribute("allCours", allCours);
        model.addAttribute("title", "Détails de l'Élève");
        return "eleves/view";
    }

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        Eleve eleve = new Eleve();
        List<Filiere> filieres = filiereService.getAllFilieres();
        model.addAttribute("eleve", eleve);
        model.addAttribute("filieres", filieres);
        model.addAttribute("title", "Nouvel Élève");
        return "eleves/form";
    }

    @PostMapping
    public String saveEleve(@ModelAttribute Eleve eleve,
                            @RequestParam(required = false) Long filiereId) {
        eleveService.saveEleve(eleve, filiereId);
        return "redirect:/eleves";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Eleve eleve = eleveService.getEleveById(id);
        List<Filiere> filieres = filiereService.getAllFilieres();
        model.addAttribute("eleve", eleve);
        model.addAttribute("filieres", filieres);
        model.addAttribute("title", "Modifier l'Élève");
        return "eleves/form";
    }

    @GetMapping("/delete/{id}")
    public String deleteEleve(@PathVariable Long id) {
        eleveService.deleteEleve(id);
        return "redirect:/eleves";
    }

    @PostMapping("/{eleveId}/cours/add")
    public String addCoursToEleve(@PathVariable Long eleveId,
                                  @RequestParam Long coursId) {
        eleveService.addCoursToEleve(eleveId, coursId);
        return "redirect:/eleves/" + eleveId;
    }

    @GetMapping("/{eleveId}/cours/remove/{coursId}")
    public String removeCoursFromEleve(@PathVariable Long eleveId,
                                       @PathVariable Long coursId) {
        eleveService.removeCoursFromEleve(eleveId, coursId);
        return "redirect:/eleves/" + eleveId;
    }
}

