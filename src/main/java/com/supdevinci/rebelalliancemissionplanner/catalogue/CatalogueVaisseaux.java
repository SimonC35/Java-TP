package com.supdevinci.rebelalliancemissionplanner.catalogue;

import java.util.List;

import com.supdevinci.rebelalliancemissionplanner.model.Vaisseau;

// Catalogue de démo extrait de SWAPI : les identifiants sont ceux de SWAPI.
public final class CatalogueVaisseaux {

    public static final List<Vaisseau> VAISSEAUX = List.of(
            new Vaisseau(10, "Millennium Falcon", 6),
            new Vaisseau(12, "X-wing", 0),
            new Vaisseau(17, "Rebel transport", 90),
            new Vaisseau(9, "Death Star", 843342));

    private CatalogueVaisseaux() {
    }
}
