package com.supdevinci.rebelalliancemissionplanner.exception;

// R6 : l'Alliance ne peut pas mener plus de missions en cours à la fois.
public class TropDeMissionsEnCoursException extends MissionException {

    public TropDeMissionsEnCoursException(int maximum) {
        super("Trop de missions en cours : " + maximum + " au maximum en même temps, terminez-en une d'abord");
    }
}
