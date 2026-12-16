package com.supdevinci.rebelalliancemissionplanner.helper;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import com.supdevinci.rebelalliancemissionplanner.model.Personnage;
import com.supdevinci.rebelalliancemissionplanner.service.PersonnageService;

import org.springframework.stereotype.Component;

@Component
public class PersonnageHelper {

    private final PersonnageService personnageService;

    public PersonnageHelper(PersonnageService personnageService) {
        this.personnageService = personnageService;
    }

    public Set<Personnage> trouverPersonnages(List<Integer> ids) {
        return ids.stream()
                .map(personnageService::trouverParId)
                .collect(Collectors.toSet());
    }
}
