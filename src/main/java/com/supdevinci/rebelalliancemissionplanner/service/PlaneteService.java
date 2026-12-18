package com.supdevinci.rebelalliancemissionplanner.service;

import java.util.List;
import java.util.UUID;

import com.supdevinci.rebelalliancemissionplanner.exception.ElementIntrouvableException;
import com.supdevinci.rebelalliancemissionplanner.model.Planete;
import com.supdevinci.rebelalliancemissionplanner.repository.PlaneteRepository;

import org.springframework.stereotype.Service;

@Service
public class PlaneteService {

    private final PlaneteRepository planeteRepository;

    public PlaneteService(PlaneteRepository planeteRepository) {
        this.planeteRepository = planeteRepository;
    }

    public List<Planete> trouverTous() {
        return planeteRepository.trouverTous();
    }

    public Planete trouverParId(UUID id) {
        return planeteRepository.trouverParId(id).orElseThrow(() -> new ElementIntrouvableException("Planète", id));
    }
}
