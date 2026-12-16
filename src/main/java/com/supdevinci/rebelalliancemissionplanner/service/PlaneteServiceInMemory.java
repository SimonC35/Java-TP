package com.supdevinci.rebelalliancemissionplanner.service;

import com.supdevinci.rebelalliancemissionplanner.exception.ElementIntrouvableException;
import com.supdevinci.rebelalliancemissionplanner.model.Planete;
import com.supdevinci.rebelalliancemissionplanner.repository.PlaneteRepository;

import org.springframework.stereotype.Service;

@Service
public class PlaneteServiceInMemory implements PlaneteService {

    private final PlaneteRepository planeteRepository;

    public PlaneteServiceInMemory(PlaneteRepository planeteRepository) {
        this.planeteRepository = planeteRepository;
    }

    @Override
    public Planete trouverParId(int id) {
        return planeteRepository.trouverParId(id).orElseThrow(() -> new ElementIntrouvableException("Planète", id));
    }
}
