package com.supdevinci.rebelalliancemissionplanner.controller;

import java.util.List;
import java.util.UUID;

import com.supdevinci.rebelalliancemissionplanner.controller.dto.ElementDTO;
import com.supdevinci.rebelalliancemissionplanner.controller.dto.ListeDTO;
import com.supdevinci.rebelalliancemissionplanner.model.Personnage;
import com.supdevinci.rebelalliancemissionplanner.service.PersonnageService;

import io.swagger.v3.oas.annotations.Parameter;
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
                .map(ElementDTO::depuis)
                .toList();
        return new ListeDTO<>(personnages);
    }

    @GetMapping("/{id}")
    public ElementDTO trouverParId(
            @Parameter(example = "5e52980e-7e0b-3e94-bd12-84f0ad8c4ce9") @PathVariable UUID id) {
        Personnage personnage = personnageService.trouverParId(id);
        return ElementDTO.depuis(personnage);
    }
}
