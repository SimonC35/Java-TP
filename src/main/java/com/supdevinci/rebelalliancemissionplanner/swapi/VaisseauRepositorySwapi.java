package com.supdevinci.rebelalliancemissionplanner.swapi;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import com.supdevinci.rebelalliancemissionplanner.model.Vaisseau;
import com.supdevinci.rebelalliancemissionplanner.repository.VaisseauRepository;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Repository;

// Les vaisseaux viennent de SWAPI, relu à chaque demande.
@Repository
@ConditionalOnProperty(name = "vaisseaux.source", havingValue = "swapi")
public class VaisseauRepositorySwapi implements VaisseauRepository {

    private final ClientSwapi client;

    public VaisseauRepositorySwapi(ClientSwapi client) {
        this.client = client;
    }

    @Override
    public List<Vaisseau> trouverTous() {
        return client.lireVaisseaux().stream()
                .map(ConvertisseurVaisseau::convertir)
                .flatMap(Optional::stream)
                .toList();
    }

    @Override
    public Optional<Vaisseau> trouverParId(UUID id) {
        return trouverTous().stream().filter(vaisseau -> vaisseau.id().equals(id)).findFirst();
    }
}
