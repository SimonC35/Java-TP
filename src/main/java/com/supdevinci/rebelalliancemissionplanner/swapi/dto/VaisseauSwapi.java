package com.supdevinci.rebelalliancemissionplanner.swapi.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

// Un vaisseau tel que SWAPI le renvoie : tout est en texte.
@JsonIgnoreProperties(ignoreUnknown = true)
public record VaisseauSwapi(String name, String passengers, String url) {
}
