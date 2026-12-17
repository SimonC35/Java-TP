package com.supdevinci.rebelalliancemissionplanner.service;

import java.util.List;

import com.supdevinci.rebelalliancemissionplanner.model.Planete;

public interface PlaneteService {

    List<Planete> trouverTous();

    Planete trouverParId(int id);
}
