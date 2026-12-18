package com.supdevinci.rebelalliancemissionplanner.repository;

import java.util.List;
import java.util.Optional;

import com.supdevinci.rebelalliancemissionplanner.model.Personnage;

public interface PersonnageRepository {

    List<Personnage> trouverTous();

    Optional<Personnage> trouverParId(int id);
}
