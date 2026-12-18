package com.supdevinci.rebelalliancemissionplanner.controller.dto;

import java.util.List;

import com.supdevinci.rebelalliancemissionplanner.model.Mission;

public record MissionDTO(int id, String nom, String statut, ElementDTO planete, ElementDTO vaisseau,
        List<ElementDTO> equipage) {

    public static MissionDTO depuis(Mission mission) {
        List<ElementDTO> equipage = mission.equipage().personnages().stream()
                .map(ElementDTO::depuis)
                .toList();
        return new MissionDTO(
                mission.id(),
                mission.nom(),
                mission.statut().name(),
                ElementDTO.depuis(mission.planete()),
                ElementDTO.depuis(mission.vaisseau()),
                equipage);
    }
}
