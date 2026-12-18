package com.supdevinci.rebelalliancemissionplanner.model;

public record Personnage(int id, String nom) {

    public Personnage {
        if (nom == null || nom.isBlank()) {
            throw new IllegalArgumentException("Le nom du personnage " + id + " est obligatoire");
        }
    }
}
