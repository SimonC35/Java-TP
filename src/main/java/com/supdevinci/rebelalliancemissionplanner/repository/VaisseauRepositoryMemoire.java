package com.supdevinci.rebelalliancemissionplanner.repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import com.supdevinci.rebelalliancemissionplanner.catalogue.CatalogueVaisseaux;
import com.supdevinci.rebelalliancemissionplanner.model.Vaisseau;

import org.springframework.stereotype.Repository;

@Repository
public class VaisseauRepositoryMemoire implements VaisseauRepository {

    @Override
    public List<Vaisseau> trouverTous() {
        return CatalogueVaisseaux.VAISSEAUX;
    }

    @Override
    public Optional<Vaisseau> trouverParId(UUID id) {
        return CatalogueVaisseaux.VAISSEAUX.stream().filter(v -> v.id().equals(id)).findFirst();
    }
}
