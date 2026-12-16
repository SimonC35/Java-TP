package com.supdevinci.rebelalliancemissionplanner.exception;

import com.supdevinci.rebelalliancemissionplanner.model.Vaisseau;

// R2 : l'équipage dépasse la capacité du vaisseau (un pilote + ses passagers).
public class EquipageTropNombreuxException extends MissionException {

    public EquipageTropNombreuxException(Vaisseau vaisseau, int tailleEquipage) {
        super("Équipage trop nombreux pour le vaisseau " + vaisseau.nom() + " (id " + vaisseau.id() + ") : "
                + tailleEquipage + " personnes pour un pilote et "
                + vaisseau.capacitePassagers() + " passager(s) au maximum");
    }
}
