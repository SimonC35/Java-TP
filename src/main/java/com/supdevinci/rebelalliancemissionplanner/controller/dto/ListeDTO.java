package com.supdevinci.rebelalliancemissionplanner.controller.dto;

import java.util.List;

// Une liste est toujours renvoyée dans un objet : on pourra y ajouter une pagination sans casser les clients.
public record ListeDTO<T>(int total, List<T> elements) {

    public ListeDTO(List<T> elements) {
        this(elements.size(), elements);
    }
}
