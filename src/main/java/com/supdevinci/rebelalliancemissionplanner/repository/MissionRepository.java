package com.supdevinci.rebelalliancemissionplanner.repository;

import java.util.List;
import java.util.Optional;

import com.supdevinci.rebelalliancemissionplanner.model.Equipage;
import com.supdevinci.rebelalliancemissionplanner.model.Mission;
import com.supdevinci.rebelalliancemissionplanner.model.Planete;
import com.supdevinci.rebelalliancemissionplanner.model.Vaisseau;

public interface MissionRepository {

    // Enregistre une nouvelle mission et lui donne son identifiant.
    Mission creer(String nom, Planete planete, Vaisseau vaisseau, Equipage equipage);

    List<Mission> trouverTous();

    Optional<Mission> trouverParId(int id);

    // Pour R3 : vrai si une mission utilise déjà ce vaisseau.
    boolean existeParVaisseauId(int vaisseauId);
}
