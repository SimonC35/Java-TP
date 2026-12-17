package com.supdevinci.rebelalliancemissionplanner.service;

import java.util.List;
import java.util.Optional;

import com.supdevinci.rebelalliancemissionplanner.model.Mission;

public interface MissionService {

    List<Mission> trouverTous();

    Optional<Mission> trouverParId(int id);

    Mission creer(String nom, int planeteId, int vaisseauId, List<Integer> personnageIds);

    Mission terminer(int id);
}
