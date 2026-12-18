package com.supdevinci.rebelalliancemissionplanner.model;

import java.util.UUID;

// capacitePassagers = places hors pilote : un équipage compte au plus capacitePassagers + 1 personnes.
public record Vaisseau(UUID id, String nom, int capacitePassagers) {

    public Vaisseau {
        if (nom == null || nom.isBlank()) {
            throw new IllegalArgumentException("Le nom du vaisseau " + id + " est obligatoire");
        }
        if (capacitePassagers < 0) {
            throw new IllegalArgumentException("Capacité négative pour le vaisseau " + nom + " : " + capacitePassagers);
        }
    }
}
