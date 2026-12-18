package com.supdevinci.rebelalliancemissionplanner.controller;

import java.net.URI;
import java.util.List;
import java.util.UUID;

import com.supdevinci.rebelalliancemissionplanner.controller.dto.CreerMissionDTO;
import com.supdevinci.rebelalliancemissionplanner.controller.dto.ListeDTO;
import com.supdevinci.rebelalliancemissionplanner.controller.dto.MissionDTO;
import com.supdevinci.rebelalliancemissionplanner.model.Mission;
import com.supdevinci.rebelalliancemissionplanner.service.MissionService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

@RestController
@RequestMapping("/missions")
public class MissionController {

    private final MissionService missionService;

    public MissionController(MissionService missionService) {
        this.missionService = missionService;
    }

    @GetMapping
    public ListeDTO<MissionDTO> trouverTous() {
        List<MissionDTO> missions = missionService.trouverTous().stream()
                .map(MissionDTO::depuis)
                .toList();
        return new ListeDTO<>(missions);
    }

    @GetMapping("/{id}")
    public ResponseEntity<MissionDTO> trouverParId(@PathVariable UUID id) {
        return ResponseEntity.of(missionService.trouverParId(id).map(MissionDTO::depuis));
    }

    @PostMapping
    public ResponseEntity<MissionDTO> creer(@RequestBody CreerMissionDTO requete) {
        Mission mission = missionService.creer(requete.nom(), requete.planeteId(), requete.vaisseauId(),
                requete.personnageIds());
        // 201 Created, avec l'adresse de la nouvelle mission dans l'en-tête Location.
        URI adresse = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(mission.id())
                .toUri();
        return ResponseEntity.created(adresse).body(MissionDTO.depuis(mission));
    }

    // Terminer est une action : le client ne choisit pas le statut, il n'envoie pas de corps.
    @PostMapping("/{id}/terminer")
    public MissionDTO terminer(@PathVariable UUID id) {
        return MissionDTO.depuis(missionService.terminer(id));
    }
}
