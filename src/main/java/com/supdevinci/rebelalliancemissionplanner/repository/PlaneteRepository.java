package com.supdevinci.rebelalliancemissionplanner.repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import com.supdevinci.rebelalliancemissionplanner.model.Planete;

public interface PlaneteRepository {

    List<Planete> trouverTous();

    Optional<Planete> trouverParId(UUID id);
}
