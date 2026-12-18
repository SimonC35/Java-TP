package com.supdevinci.rebelalliancemissionplanner.controller.dto;

import java.util.UUID;

import com.supdevinci.rebelalliancemissionplanner.model.Personnage;
import com.supdevinci.rebelalliancemissionplanner.model.Planete;
import com.supdevinci.rebelalliancemissionplanner.model.Vaisseau;

// Un élément du catalogue (planète, vaisseau, personnage) tel que l'API le renvoie.
public record ElementDTO(UUID id, String nom) {

    public static ElementDTO depuis(Planete planete) {
        return new ElementDTO(planete.id(), planete.nom());
    }

    public static ElementDTO depuis(Vaisseau vaisseau) {
        return new ElementDTO(vaisseau.id(), vaisseau.nom());
    }

    public static ElementDTO depuis(Personnage personnage) {
        return new ElementDTO(personnage.id(), personnage.nom());
    }
}
