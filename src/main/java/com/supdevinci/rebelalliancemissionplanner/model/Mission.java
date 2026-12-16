package com.supdevinci.rebelalliancemissionplanner.model;

import com.supdevinci.rebelalliancemissionplanner.exception.EquipageTropNombreuxException;

public record Mission(int id, String nom, Planete planete, Vaisseau vaisseau, Equipage equipage) {

    public Mission {
        // R2 : un pilote + les passagers
        int taille = equipage.personnages().size();
        if (taille > vaisseau.capacitePassagers() + 1) {
            throw new EquipageTropNombreuxException(vaisseau, taille);
        }
    }
}
