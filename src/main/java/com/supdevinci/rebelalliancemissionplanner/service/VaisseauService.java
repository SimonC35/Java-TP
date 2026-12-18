package com.supdevinci.rebelalliancemissionplanner.service;

import java.util.List;
import java.util.UUID;

import com.supdevinci.rebelalliancemissionplanner.exception.ElementIntrouvableException;
import com.supdevinci.rebelalliancemissionplanner.model.Vaisseau;
import com.supdevinci.rebelalliancemissionplanner.repository.VaisseauRepository;

import org.springframework.stereotype.Service;

@Service
public class VaisseauService {

    private final VaisseauRepository vaisseauRepository;

    public VaisseauService(VaisseauRepository vaisseauRepository) {
        this.vaisseauRepository = vaisseauRepository;
    }

    public List<Vaisseau> trouverTous() {
        return vaisseauRepository.trouverTous();
    }

    public Vaisseau trouverParId(UUID id) {
        return vaisseauRepository.trouverParId(id).orElseThrow(() -> new ElementIntrouvableException("Vaisseau", id));
    }
}
