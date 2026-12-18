package com.supdevinci.rebelalliancemissionplanner.model;

import java.util.UUID;

public record Personnage(UUID id, String nom) {

    public Personnage {
        if (nom == null || nom.isBlank()) {
            throw new IllegalArgumentException("Le nom du personnage " + id + " est obligatoire");
        }
    }
}
