package com.supdevinci.rebelalliancemissionplanner.controller;

import java.util.List;

import com.supdevinci.rebelalliancemissionplanner.controller.dto.ElementDTO;
import com.supdevinci.rebelalliancemissionplanner.controller.dto.ListeDTO;
import com.supdevinci.rebelalliancemissionplanner.model.Vaisseau;
import com.supdevinci.rebelalliancemissionplanner.service.VaisseauService;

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
                .map(v -> new ElementDTO(v.id(), v.nom()))
                .toList();
        return new ListeDTO<>(vaisseaux);
    }

    @GetMapping("/{id}")
    public ElementDTO trouverParId(@PathVariable int id) {
        Vaisseau vaisseau = vaisseauService.trouverParId(id);
        return new ElementDTO(vaisseau.id(), vaisseau.nom());
    }
}
