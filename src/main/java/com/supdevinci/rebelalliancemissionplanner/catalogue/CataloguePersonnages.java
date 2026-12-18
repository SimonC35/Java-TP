package com.supdevinci.rebelalliancemissionplanner.catalogue;

import java.util.List;

import com.supdevinci.rebelalliancemissionplanner.model.Personnage;

// Catalogue de démo extrait de SWAPI : les identifiants sont ceux de SWAPI.
public final class CataloguePersonnages {

    public static final List<Personnage> PERSONNAGES = List.of(
            new Personnage(1, "Luke Skywalker"),
            new Personnage(5, "Leia Organa"),
            new Personnage(9, "Biggs Darklighter"),
            new Personnage(13, "Chewbacca"),
            new Personnage(14, "Han Solo"),
            new Personnage(18, "Wedge Antilles"),
            new Personnage(19, "Jek Tono Porkins"),
            new Personnage(25, "Lando Calrissian"),
            new Personnage(31, "Nien Nunb"));

    private CataloguePersonnages() {
    }
}
