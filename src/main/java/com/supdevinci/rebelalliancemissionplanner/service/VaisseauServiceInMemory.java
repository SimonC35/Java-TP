package com.supdevinci.rebelalliancemissionplanner.service;

import java.util.List;

import com.supdevinci.rebelalliancemissionplanner.exception.ElementIntrouvableException;
import com.supdevinci.rebelalliancemissionplanner.model.Vaisseau;
import com.supdevinci.rebelalliancemissionplanner.repository.VaisseauRepository;

import org.springframework.stereotype.Service;

@Service
public class VaisseauServiceInMemory implements VaisseauService {

    private final VaisseauRepository vaisseauRepository;

    public VaisseauServiceInMemory(VaisseauRepository vaisseauRepository) {
        this.vaisseauRepository = vaisseauRepository;
    }

    @Override
    public List<Vaisseau> trouverTous() {
        return vaisseauRepository.trouverTous();
    }

    @Override
    public Vaisseau trouverParId(int id) {
        return vaisseauRepository.trouverParId(id).orElseThrow(() -> new ElementIntrouvableException("Vaisseau", id));
    }
}
