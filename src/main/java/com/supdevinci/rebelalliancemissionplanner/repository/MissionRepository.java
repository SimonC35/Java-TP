package com.supdevinci.rebelalliancemissionplanner.repository;

import java.util.List;
import java.util.Optional;

import com.supdevinci.rebelalliancemissionplanner.model.Equipage;
import com.supdevinci.rebelalliancemissionplanner.model.Mission;
import com.supdevinci.rebelalliancemissionplanner.model.Planete;
import com.supdevinci.rebelalliancemissionplanner.model.Vaisseau;

public interface MissionRepository {

    // Enregistre une nouvelle mission et lui donne son identifiant.
    Mission create(String nom, Planete planete, Vaisseau vaisseau, Equipage equipage);

    List<Mission> findAll();

    Optional<Mission> findById(int id);

    // Pour R3 : vrai si une mission utilise déjà ce vaisseau.
    boolean existsByVaisseauId(int vaisseauId);
}
