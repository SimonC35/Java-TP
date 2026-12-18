package com.supdevinci.rebelalliancemissionplanner.repository;

import java.util.List;
import java.util.UUID;

import com.supdevinci.rebelalliancemissionplanner.model.StatutMission;
import com.supdevinci.rebelalliancemissionplanner.model.Mission;
import com.supdevinci.rebelalliancemissionplanner.model.Personnage;

public record MissionFichier(UUID id, String nom, StatutMission statut, UUID planeteId, UUID vaisseauId,
        List<UUID> personnageIds) {

    public static MissionFichier depuis(Mission mission) {
        List<UUID> personnageIds = mission.equipage().personnages().stream()
                .map(Personnage::id)
                .sorted()
                .toList();
        return new MissionFichier(mission.id(), mission.nom(), mission.statut(),
                mission.planete().id(), mission.vaisseau().id(), personnageIds);
    }
}
