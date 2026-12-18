package com.supdevinci.rebelalliancemissionplanner.controller;

import java.util.List;
import java.util.UUID;

import com.supdevinci.rebelalliancemissionplanner.controller.dto.ElementDTO;
import com.supdevinci.rebelalliancemissionplanner.controller.dto.ListeDTO;
import com.supdevinci.rebelalliancemissionplanner.model.Planete;
import com.supdevinci.rebelalliancemissionplanner.service.PlaneteService;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/planetes")
public class PlaneteController {

    private final PlaneteService planeteService;

    public PlaneteController(PlaneteService planeteService) {
        this.planeteService = planeteService;
    }

    @GetMapping
    public ListeDTO<ElementDTO> trouverTous() {
        List<ElementDTO> planetes = planeteService.trouverTous().stream()
                .map(ElementDTO::depuis)
                .toList();
        return new ListeDTO<>(planetes);
    }

    @GetMapping("/{id}")
    public ElementDTO trouverParId(@PathVariable UUID id) {
        Planete planete = planeteService.trouverParId(id);
        return ElementDTO.depuis(planete);
    }
}
