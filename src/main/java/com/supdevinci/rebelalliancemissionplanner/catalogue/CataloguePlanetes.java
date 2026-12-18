package com.supdevinci.rebelalliancemissionplanner.catalogue;

import static com.supdevinci.rebelalliancemissionplanner.catalogue.IdentifiantSwapi.planete;

import java.util.List;

import com.supdevinci.rebelalliancemissionplanner.model.Planete;

// Catalogue de démo extrait de SWAPI : les UUID sont dérivés des numéros SWAPI (voir IdentifiantSwapi).
public final class CataloguePlanetes {

    public static final List<Planete> PLANETES = List.of(
            new Planete(planete(1), "Tatooine"),
            new Planete(planete(2), "Alderaan"),
            new Planete(planete(3), "Yavin IV"),
            new Planete(planete(4), "Hoth"));

    private CataloguePlanetes() {
    }
}
