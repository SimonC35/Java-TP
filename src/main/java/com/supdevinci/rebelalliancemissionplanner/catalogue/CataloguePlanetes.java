package com.supdevinci.rebelalliancemissionplanner.catalogue;

import java.util.List;

import com.supdevinci.rebelalliancemissionplanner.model.Planete;

// Catalogue de démo extrait de SWAPI : les identifiants sont ceux de SWAPI.
public final class CataloguePlanetes {

    public static final List<Planete> PLANETES = List.of(
            new Planete(1, "Tatooine"),
            new Planete(2, "Alderaan"),
            new Planete(3, "Yavin IV"),
            new Planete(4, "Hoth"));

    private CataloguePlanetes() {
    }
}
