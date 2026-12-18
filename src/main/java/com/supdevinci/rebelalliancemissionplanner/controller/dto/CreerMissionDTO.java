package com.supdevinci.rebelalliancemissionplanner.controller.dto;

import java.util.List;
import java.util.UUID;

// Corps JSON reçu par POST /missions : on désigne les éléments par leurs identifiants.
public record CreerMissionDTO(String nom, UUID planeteId, UUID vaisseauId, List<UUID> personnageIds) {
}
