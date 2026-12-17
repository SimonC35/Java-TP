package com.supdevinci.rebelalliancemissionplanner.service;

import java.util.List;

import com.supdevinci.rebelalliancemissionplanner.model.Vaisseau;

public interface VaisseauService {

    List<Vaisseau> trouverTous();

    Vaisseau trouverParId(int id);
}
