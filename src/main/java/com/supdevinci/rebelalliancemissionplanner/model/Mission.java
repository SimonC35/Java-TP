package com.supdevinci.rebelalliancemissionplanner.model;

public record Mission(int id, String nom, Planete planete, Vaisseau vaisseau, Equipage equipage) {
}
