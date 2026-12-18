package com.supdevinci.rebelalliancemissionplanner.model;

import java.util.UUID;

public record Mission(UUID id, String nom, StatutMission statut, Planete planete, Vaisseau vaisseau, Equipage equipage) {
}
