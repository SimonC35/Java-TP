package com.supdevinci.rebelalliancemissionplanner.exception;

import com.supdevinci.rebelalliancemissionplanner.model.Vaisseau;

// R3 : le vaisseau est déjà engagé sur une autre mission.
public class VaisseauDejaEngageException extends MissionException {

    public VaisseauDejaEngageException(Vaisseau vaisseau) {
        super("Le vaisseau " + vaisseau.nom() + " (id " + vaisseau.id() + ") est déjà engagé sur une autre mission");
    }
}
