package com.supdevinci.rebelalliancemissionplanner.controller;

import java.util.List;

import com.supdevinci.rebelalliancemissionplanner.controller.dto.ElementDTO;
import com.supdevinci.rebelalliancemissionplanner.controller.dto.ListeDTO;
import com.supdevinci.rebelalliancemissionplanner.model.Personnage;
import com.supdevinci.rebelalliancemissionplanner.service.PersonnageService;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/personnages")
public class PersonnageController {

    private final PersonnageService personnageService;

    public PersonnageController(PersonnageService personnageService) {
        this.personnageService = personnageService;
    }

    @GetMapping
    public ListeDTO<ElementDTO> trouverTous() {
        List<ElementDTO> personnages = personnageService.trouverTous().stream()
                .map(p -> new ElementDTO(p.id(), p.nom()))
                .toList();
        return new ListeDTO<>(personnages);
    }

    @GetMapping("/{id}")
    public ElementDTO trouverParId(@PathVariable int id) {
        Personnage personnage = personnageService.trouverParId(id);
        return new ElementDTO(personnage.id(), personnage.nom());
    }
}
