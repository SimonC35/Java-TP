package com.supdevinci.rebelalliancemissionplanner.repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import com.supdevinci.rebelalliancemissionplanner.catalogue.CataloguePersonnages;
import com.supdevinci.rebelalliancemissionplanner.model.Personnage;

import org.springframework.stereotype.Repository;

@Repository
public class PersonnageRepositoryMemoire implements PersonnageRepository {

    @Override
    public List<Personnage> trouverTous() {
        return CataloguePersonnages.PERSONNAGES;
    }

    @Override
    public Optional<Personnage> trouverParId(UUID id) {
        return CataloguePersonnages.PERSONNAGES.stream().filter(p -> p.id().equals(id)).findFirst();
    }
}
