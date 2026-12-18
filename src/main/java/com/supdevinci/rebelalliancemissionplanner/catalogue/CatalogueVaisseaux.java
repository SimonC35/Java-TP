package com.supdevinci.rebelalliancemissionplanner.catalogue;

import static com.supdevinci.rebelalliancemissionplanner.catalogue.IdentifiantSwapi.vaisseau;

import java.util.List;

import com.supdevinci.rebelalliancemissionplanner.model.Vaisseau;

// Catalogue de démo extrait de SWAPI : les UUID sont dérivés des numéros SWAPI (voir IdentifiantSwapi).
public final class CatalogueVaisseaux {

    public static final List<Vaisseau> VAISSEAUX = List.of(
            new Vaisseau(vaisseau(10), "Millennium Falcon", 6),
            new Vaisseau(vaisseau(12), "X-wing", 0),
            new Vaisseau(vaisseau(17), "Rebel transport", 90),
            new Vaisseau(vaisseau(9), "Death Star", 843342));

    private CatalogueVaisseaux() {
    }
}
