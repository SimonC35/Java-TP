package com.supdevinci.rebelalliancemissionplanner.repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import com.supdevinci.rebelalliancemissionplanner.model.Vaisseau;

public interface VaisseauRepository {

    List<Vaisseau> trouverTous();

    Optional<Vaisseau> trouverParId(UUID id);
}
