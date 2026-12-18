package com.supdevinci.rebelalliancemissionplanner.model;

public record Planete(int id, String nom) {

    public Planete {
        if (nom == null || nom.isBlank()) {
            throw new IllegalArgumentException("Le nom de la planète " + id + " est obligatoire");
        }
    }
}
