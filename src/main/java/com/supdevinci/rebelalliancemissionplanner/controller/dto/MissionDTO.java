package com.supdevinci.rebelalliancemissionplanner.controller.dto;

import java.util.List;

import com.supdevinci.rebelalliancemissionplanner.model.Mission;

public record MissionDTO(int id, String nom, String status, ElementDTO planete, ElementDTO vaisseau,
        List<ElementDTO> equipage) {

    public static MissionDTO depuis(Mission mission) {
        List<ElementDTO> equipage = mission.equipage().personnages().stream()
                .map(p -> new ElementDTO(p.id(), p.nom()))
                .toList();
        return new MissionDTO(
                mission.id(),
                mission.nom(),
                mission.status().name(),
                new ElementDTO(mission.planete().id(), mission.planete().nom()),
                new ElementDTO(mission.vaisseau().id(), mission.vaisseau().nom()),
                equipage);
    }
}
