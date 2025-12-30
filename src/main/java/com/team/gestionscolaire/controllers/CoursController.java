package com.team.gestionscolaire.controllers;

import com.team.gestionscolaire.entities.Cours;
import com.team.gestionscolaire.entities.Filiere;
import com.team.gestionscolaire.services.CoursService;
import com.team.gestionscolaire.services.FiliereService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Controller
@RequestMapping("/cours")
public class CoursController {

    private final CoursService coursService;
    private final FiliereService filiereService;

    public CoursController(CoursService coursService,
                           FiliereService filiereService) {
        this.coursService = coursService;
        this.filiereService = filiereService;
    }

    @GetMapping
    public String listCours(Model model) {
        List<Cours> cours = coursService.getAllCours();
        model.addAttribute("cours", cours);
        model.addAttribute("title", "Liste des Cours");
        return "cours/list";
    }

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        Cours cours = new Cours();
        List<Filiere> filieres = filiereService.getAllFilieres();
        model.addAttribute("cours", cours);
        model.addAttribute("filieres", filieres);
        model.addAttribute("title", "Nouveau Cours");
        return "cours/form";
    }

    @PostMapping
    public String saveCours(@ModelAttribute Cours cours,
                            @RequestParam(required = false) Long filiereId) {
        coursService.saveCours(cours, filiereId);
        return "redirect:/cours";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Cours cours = coursService.getCoursById(id);
        List<Filiere> filieres = filiereService.getAllFilieres();
        model.addAttribute("cours", cours);
        model.addAttribute("filieres", filieres);
        model.addAttribute("title", "Modifier le Cours");
        return "cours/form";
    }

    @GetMapping("/delete/{id}")
    public String deleteCours(@PathVariable Long id) {
        coursService.deleteCours(id);
        return "redirect:/cours";
    }
}
