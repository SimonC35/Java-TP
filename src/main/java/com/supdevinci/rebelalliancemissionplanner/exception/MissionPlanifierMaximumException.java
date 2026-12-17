package com.supdevinci.rebelalliancemissionplanner.exception;

// R6 : l'Alliance ne peut pas mener plus de missions en cours à la fois.
public class MissionPlanifierMaximumException extends MissionException {

    public MissionPlanifierMaximumException(int maximum) {
        super("Nombre maximum de missions planifier déjà atteint : " + maximum + " missions autorisées");
    }
}
