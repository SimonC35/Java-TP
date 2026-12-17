package com.supdevinci.rebelalliancemissionplanner.controller.dto;

import java.util.List;

// Corps JSON reçu par POST /missions : on désigne les éléments par leurs identifiants.
public record CreerMissionDTO(String nom, int planeteId, int vaisseauId, List<Integer> personnageIds) {
}
