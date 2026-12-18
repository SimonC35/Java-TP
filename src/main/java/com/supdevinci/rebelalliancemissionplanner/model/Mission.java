package com.supdevinci.rebelalliancemissionplanner.model;

public record Mission(int id, String nom, StatutMission statut, Planete planete, Vaisseau vaisseau, Equipage equipage) {
}
