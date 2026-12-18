package com.supdevinci.rebelalliancemissionplanner.repository;

import java.util.List;

import com.supdevinci.rebelalliancemissionplanner.model.StatutMission;
import com.supdevinci.rebelalliancemissionplanner.model.Mission;
import com.supdevinci.rebelalliancemissionplanner.model.Personnage;

public record MissionFichier(int id, String nom, StatutMission statut, int planeteId, int vaisseauId,
        List<Integer> personnageIds) {

    public static MissionFichier depuis(Mission mission) {
        List<Integer> personnageIds = mission.equipage().personnages().stream()
                .map(Personnage::id)
                .sorted()
                .toList();
        return new MissionFichier(mission.id(), mission.nom(), mission.statut(),
                mission.planete().id(), mission.vaisseau().id(), personnageIds);
    }
}
