package com.supdevinci.rebelalliancemissionplanner.repository;

import java.util.List;
import java.util.Optional;

import com.supdevinci.rebelalliancemissionplanner.catalogue.CataloguePlanetes;
import com.supdevinci.rebelalliancemissionplanner.model.Planete;

import org.springframework.stereotype.Repository;

@Repository
public class PlaneteRepositoryMemoire implements PlaneteRepository {

    @Override
    public List<Planete> trouverTous() {
        return CataloguePlanetes.PLANETES;
    }

    @Override
    public Optional<Planete> trouverParId(int id) {
        return CataloguePlanetes.PLANETES.stream().filter(p -> p.id() == id).findFirst();
    }
}
