package com.supdevinci.rebelalliancemissionplanner.repository;

import java.util.List;
import java.util.Optional;

import com.supdevinci.rebelalliancemissionplanner.mock.PersonnageMock;
import com.supdevinci.rebelalliancemissionplanner.model.Personnage;

import org.springframework.stereotype.Repository;

@Repository
public class PersonnageRepositoryInMemory implements PersonnageRepository {

    @Override
    public List<Personnage> trouverTous() {
        return PersonnageMock.PERSONNAGES;
    }

    @Override
    public Optional<Personnage> trouverParId(int id) {
        return PersonnageMock.PERSONNAGES.stream().filter(p -> p.id() == id).findFirst();
    }
}
