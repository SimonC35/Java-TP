package com.supdevinci.rebelalliancemissionplanner.repository;

import java.util.List;
import java.util.Optional;

import com.supdevinci.rebelalliancemissionplanner.mock.PlaneteMock;
import com.supdevinci.rebelalliancemissionplanner.model.Planete;

import org.springframework.stereotype.Repository;

@Repository
public class PlaneteRepositoryInMemory implements PlaneteRepository {

    @Override
    public List<Planete> trouverTous() {
        return PlaneteMock.PLANETES;
    }

    @Override
    public Optional<Planete> trouverParId(int id) {
        return PlaneteMock.PLANETES.stream().filter(p -> p.id() == id).findFirst();
    }
}
