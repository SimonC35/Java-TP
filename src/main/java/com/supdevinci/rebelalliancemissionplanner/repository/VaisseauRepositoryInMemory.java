package com.supdevinci.rebelalliancemissionplanner.repository;

import java.util.List;
import java.util.Optional;

import com.supdevinci.rebelalliancemissionplanner.mock.VaisseauMock;
import com.supdevinci.rebelalliancemissionplanner.model.Vaisseau;

import org.springframework.stereotype.Repository;

@Repository
public class VaisseauRepositoryInMemory implements VaisseauRepository {

    @Override
    public List<Vaisseau> trouverTous() {
        return VaisseauMock.VAISSEAUX;
    }

    @Override
    public Optional<Vaisseau> trouverParId(int id) {
        return VaisseauMock.VAISSEAUX.stream().filter(v -> v.id() == id).findFirst();
    }
}
