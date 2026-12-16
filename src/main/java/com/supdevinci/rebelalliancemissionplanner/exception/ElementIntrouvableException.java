package com.supdevinci.rebelalliancemissionplanner.exception;

// R1 : l'élément demandé (planète, vaisseau, personnage, mission) n'existe pas.
public class ElementIntrouvableException extends MissionException {

    public ElementIntrouvableException(String type, int id) {
        super(type + " introuvable : aucun élément avec l'identifiant " + id);
    }
}
