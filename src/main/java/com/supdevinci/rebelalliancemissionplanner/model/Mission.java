package com.supdevinci.rebelalliancemissionplanner.model;

import com.supdevinci.rebelalliancemissionplanner.enums.StatutMission;

public record Mission(int id, String nom, StatutMission status, Planete planete, Vaisseau vaisseau, Equipage equipage) {
}
