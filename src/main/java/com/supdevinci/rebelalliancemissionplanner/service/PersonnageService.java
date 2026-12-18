package com.supdevinci.rebelalliancemissionplanner.service;

import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

import com.supdevinci.rebelalliancemissionplanner.exception.ElementIntrouvableException;
import com.supdevinci.rebelalliancemissionplanner.model.Personnage;
import com.supdevinci.rebelalliancemissionplanner.repository.PersonnageRepository;

import org.springframework.stereotype.Service;

@Service
public class PersonnageService {

    private final PersonnageRepository personnageRepository;

    public PersonnageService(PersonnageRepository personnageRepository) {
        this.personnageRepository = personnageRepository;
    }

    public List<Personnage> trouverTous() {
        return personnageRepository.trouverTous();
    }

    public Personnage trouverParId(UUID id) {
        return personnageRepository.trouverParId(id).orElseThrow(() -> new ElementIntrouvableException("Personnage", id));
    }

    public Set<Personnage> trouverParIds(List<UUID> ids) {
        return ids.stream().map(this::trouverParId).collect(Collectors.toSet());
    }
}
