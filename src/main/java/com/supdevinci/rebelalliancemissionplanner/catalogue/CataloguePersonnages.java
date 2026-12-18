package com.supdevinci.rebelalliancemissionplanner.catalogue;

import static com.supdevinci.rebelalliancemissionplanner.catalogue.IdentifiantSwapi.personnage;

import java.util.List;

import com.supdevinci.rebelalliancemissionplanner.model.Personnage;

// Catalogue de démo extrait de SWAPI : les UUID sont dérivés des numéros SWAPI (voir IdentifiantSwapi).
public final class CataloguePersonnages {

    public static final List<Personnage> PERSONNAGES = List.of(
            new Personnage(personnage(1), "Luke Skywalker"),
            new Personnage(personnage(5), "Leia Organa"),
            new Personnage(personnage(9), "Biggs Darklighter"),
            new Personnage(personnage(13), "Chewbacca"),
            new Personnage(personnage(14), "Han Solo"),
            new Personnage(personnage(18), "Wedge Antilles"),
            new Personnage(personnage(19), "Jek Tono Porkins"),
            new Personnage(personnage(25), "Lando Calrissian"),
            new Personnage(personnage(31), "Nien Nunb"));

    private CataloguePersonnages() {
    }
}
