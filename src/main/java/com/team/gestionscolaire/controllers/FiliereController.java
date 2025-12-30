package com.team.gestionscolaire.controllers;

import com.team.gestionscolaire.entities.Filiere;
import com.team.gestionscolaire.entities.Eleve;
import com.team.gestionscolaire.entities.Cours;
import com.team.gestionscolaire.services.FiliereService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Controller
@RequestMapping("/filieres")
public class FiliereController {

    private final FiliereService filiereService;

    public FiliereController(FiliereService filiereService) {
        this.filiereService = filiereService;
    }

    @GetMapping
    public String listFilieres(Model model) {
        List<Filiere> filieres = filiereService.getAllFilieres();
        model.addAttribute("filieres", filieres);
        model.addAttribute("title", "Liste des Filières");
        return "filieres/list";
    }

    @GetMapping("/{id}")
    public String viewFiliere(@PathVariable Long id, Model model) {
        Filiere filiere = filiereService.getFiliereById(id);
        List<Eleve> eleves = filiereService.getElevesByFiliere(id);
        List<Cours> cours = filiereService.getCoursByFiliere(id);

        model.addAttribute("filiere", filiere);
        model.addAttribute("eleves", eleves);
        model.addAttribute("cours", cours);
        model.addAttribute("title", "Détails de la Filière");
        return "filieres/view";
    }

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        Filiere filiere = new Filiere();
        model.addAttribute("filiere", filiere);
        model.addAttribute("title", "Nouvelle Filière");
        return "filieres/form";
    }

    @PostMapping
    public String saveFiliere(@ModelAttribute Filiere filiere) {
        filiereService.saveFiliere(filiere);
        return "redirect:/filieres";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Filiere filiere = filiereService.getFiliereById(id);
        model.addAttribute("filiere", filiere);
        model.addAttribute("title", "Modifier la Filière");
        return "filieres/form";
    }

    @GetMapping("/delete/{id}")
    public String deleteFiliere(@PathVariable Long id) {
        filiereService.deleteFiliere(id);
        return "redirect:/filieres";
    }
}
