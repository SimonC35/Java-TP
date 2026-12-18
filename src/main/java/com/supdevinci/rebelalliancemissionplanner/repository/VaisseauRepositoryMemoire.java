package com.supdevinci.rebelalliancemissionplanner.repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import com.supdevinci.rebelalliancemissionplanner.catalogue.CatalogueVaisseaux;
import com.supdevinci.rebelalliancemissionplanner.model.Vaisseau;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Repository;

@Repository
@ConditionalOnProperty(name = "vaisseaux.source", havingValue = "memoire")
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
