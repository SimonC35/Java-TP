package com.supdevinci.rebelalliancemissionplanner.catalogue;

import static com.supdevinci.rebelalliancemissionplanner.catalogue.IdentifiantSwapi.vaisseau;

import java.util.List;

import com.supdevinci.rebelalliancemissionplanner.model.Vaisseau;

// Mêmes vaisseaux que la première page de SWAPI, pour pouvoir changer de source sans perdre de mission.
// Le Star Destroyer (3) est absent des deux côtés : sa capacité est inconnue.
// Extrait de SWAPI : les UUID sont dérivés des numéros SWAPI (voir IdentifiantSwapi).
public final class CatalogueVaisseaux {

    public static final List<Vaisseau> VAISSEAUX = List.of(
            new Vaisseau(vaisseau(2), "CR90 corvette", 600),
            new Vaisseau(vaisseau(5), "Sentinel-class landing craft", 75),
            new Vaisseau(vaisseau(9), "Death Star", 843342),
            new Vaisseau(vaisseau(10), "Millennium Falcon", 6),
            new Vaisseau(vaisseau(11), "Y-wing", 0),
            new Vaisseau(vaisseau(12), "X-wing", 0),
            new Vaisseau(vaisseau(13), "TIE Advanced x1", 0),
            new Vaisseau(vaisseau(15), "Executor", 38000),
            new Vaisseau(vaisseau(17), "Rebel transport", 90));

    private CatalogueVaisseaux() {
    }
}
