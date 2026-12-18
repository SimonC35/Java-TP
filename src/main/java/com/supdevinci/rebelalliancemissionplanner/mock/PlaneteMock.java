package com.supdevinci.rebelalliancemissionplanner.mock;

import java.util.List;

import com.supdevinci.rebelalliancemissionplanner.model.Planete;

// Catalogue de démo extrait de SWAPI : les identifiants sont ceux de SWAPI.
public final class PlaneteMock {

    public static final List<Planete> PLANETES = List.of(
            new Planete(1, "Tatooine"),
            new Planete(2, "Alderaan"),
            new Planete(3, "Yavin IV"),
            new Planete(4, "Hoth"));

    private PlaneteMock() {
    }
}
