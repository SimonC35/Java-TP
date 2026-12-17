package com.supdevinci.rebelalliancemissionplanner.service;

import com.supdevinci.rebelalliancemissionplanner.exception.ElementIntrouvableException;
import com.supdevinci.rebelalliancemissionplanner.model.Personnage;
import com.supdevinci.rebelalliancemissionplanner.repository.PersonnageRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PersonnageServiceInMemory implements PersonnageService {

    private final PersonnageRepository personnageRepository;

    public PersonnageServiceInMemory(PersonnageRepository personnageRepository) {
        this.personnageRepository = personnageRepository;
    }

    @Override
    public List<Personnage> trouverTous() {
        return personnageRepository.trouverTous();
    }

    @Override
    public Personnage trouverParId(int id) {
        return personnageRepository.trouverParId(id).orElseThrow(() -> new ElementIntrouvableException("Personnage", id));
    }
}
