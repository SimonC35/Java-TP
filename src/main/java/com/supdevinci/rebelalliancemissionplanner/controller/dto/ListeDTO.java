package com.supdevinci.rebelalliancemissionplanner.controller.dto;

import java.util.List;

public record ListeDTO<T>(int total, List<T> elements) {

    public ListeDTO(List<T> elements) {
        this(elements.size(), elements);
    }
}
