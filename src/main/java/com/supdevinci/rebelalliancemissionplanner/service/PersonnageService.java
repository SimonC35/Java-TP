package com.supdevinci.rebelalliancemissionplanner.service;

import com.supdevinci.rebelalliancemissionplanner.model.Personnage;

import java.util.List;

public interface PersonnageService {

    List<Personnage> trouverTous();

    Personnage trouverParId(int id);
}
