package com.supdevinci.rebelalliancemissionplanner.repository;

import java.util.List;
import java.util.Optional;

import com.supdevinci.rebelalliancemissionplanner.model.Planete;

public interface PlaneteRepository {

    List<Planete> trouverTous();

    Optional<Planete> trouverParId(int id);
}
