package com.supdevinci.rebelalliancemissionplanner.repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import com.supdevinci.rebelalliancemissionplanner.model.Equipage;
import com.supdevinci.rebelalliancemissionplanner.model.Mission;
import com.supdevinci.rebelalliancemissionplanner.model.Planete;
import com.supdevinci.rebelalliancemissionplanner.model.StatutMission;
import com.supdevinci.rebelalliancemissionplanner.model.Vaisseau;

public interface MissionRepository {

    // Enregistre une nouvelle mission et lui donne son identifiant.
    Mission creer(String nom, StatutMission statut, Planete planete, Vaisseau vaisseau, Equipage equipage);

    // Remplace la mission qui a le même identifiant.
    void mettreAJour(Mission mission);

    List<Mission> trouverTous();

    Optional<Mission> trouverParId(UUID id);

    // R3 : vrai si une mission NON TERMINÉE utilise déjà ce vaisseau.
    boolean vaisseauEstEngage(UUID vaisseauId);
}
