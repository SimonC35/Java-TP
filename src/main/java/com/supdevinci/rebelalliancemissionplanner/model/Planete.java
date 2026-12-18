package com.supdevinci.rebelalliancemissionplanner.model;

import java.util.UUID;

public record Planete(UUID id, String nom) {

    public Planete {
        if (nom == null || nom.isBlank()) {
            throw new IllegalArgumentException("Le nom de la planète " + id + " est obligatoire");
        }
    }
}
