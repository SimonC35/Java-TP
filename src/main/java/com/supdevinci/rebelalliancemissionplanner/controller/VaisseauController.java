package com.supdevinci.rebelalliancemissionplanner.controller;

import java.util.List;
import java.util.UUID;

import com.supdevinci.rebelalliancemissionplanner.controller.dto.ElementDTO;
import com.supdevinci.rebelalliancemissionplanner.controller.dto.ListeDTO;
import com.supdevinci.rebelalliancemissionplanner.model.Vaisseau;
import com.supdevinci.rebelalliancemissionplanner.service.VaisseauService;

import io.swagger.v3.oas.annotations.Parameter;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/vaisseaux")
public class VaisseauController {

    private final VaisseauService vaisseauService;

    public VaisseauController(VaisseauService vaisseauService) {
        this.vaisseauService = vaisseauService;
    }

    @GetMapping
    public ListeDTO<ElementDTO> trouverTous() {
        List<ElementDTO> vaisseaux = vaisseauService.trouverTous().stream()
                .map(ElementDTO::depuis)
                .toList();
        return new ListeDTO<>(vaisseaux);
    }

    @GetMapping("/{id}")
    public ElementDTO trouverParId(
            @Parameter(example = "020c6a86-31ae-3556-9fd2-90e8d866ddb8") @PathVariable UUID id) {
        Vaisseau vaisseau = vaisseauService.trouverParId(id);
        return ElementDTO.depuis(vaisseau);
    }
}
