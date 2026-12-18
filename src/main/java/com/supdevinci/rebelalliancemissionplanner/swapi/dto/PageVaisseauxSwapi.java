package com.supdevinci.rebelalliancemissionplanner.swapi.dto;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

// Une page de GET /starships/ : seuls les vaisseaux nous intéressent.
@JsonIgnoreProperties(ignoreUnknown = true)
public record PageVaisseauxSwapi(List<VaisseauSwapi> results) {
}
