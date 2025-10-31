package org.uasz.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.uasz.entities.Enseignant;
import org.uasz.services.EnseignantService;

import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/enseignant")
public class EnseignantController {

    @Autowired
    private EnseignantService enseignantService;

    @GetMapping("/index")
    public String index(Model model) {
        List<Enseignant> enseignants = enseignantService.getAll();
        model.addAttribute("enseignants", enseignants);
        return "enseignant-liste";
    }

    @GetMapping("/create")
    public String showAddForm(Model model) {
        model.addAttribute("enseignant", new Enseignant());
        return "enseignant-ajout";
    }



    @PostMapping("/save")
    public String saveEnseignant(@ModelAttribute("enseignant") Enseignant enseignant) {
        enseignantService.add(enseignant);
        return "redirect:/enseignant/index";
    }

    @GetMapping("/edit/{id}")
    public String showUpdateForm(@PathVariable("id") Long id, Model model) {
        Optional<Enseignant> enseignant = enseignantService.getById(id);
        if (enseignant.isPresent()) {
            model.addAttribute("enseignant", enseignant.get());
            return "enseignant-edit";
        }
        return "redirect:/enseignant/index";
    }

    @PostMapping("/update/{id}")
    public String updateEnseignant(@PathVariable("id") Long id, @ModelAttribute("enseignant") Enseignant enseignantDetails) {
        enseignantService.update(id, enseignantDetails);
        return "redirect:/enseignant/index";
    }

    @GetMapping("/delete/{id}")
    public String deleteEnseignant(@PathVariable("id") Long id) {
        enseignantService.delete(id);
        return "redirect:/enseignant/index";
    }
}


