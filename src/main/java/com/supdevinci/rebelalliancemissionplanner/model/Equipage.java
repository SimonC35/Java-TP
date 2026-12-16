package com.supdevinci.rebelalliancemissionplanner.model;

import java.util.Set;

public record Equipage(int id, Set<Personnage> personnages) {
}
