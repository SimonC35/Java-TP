package com.supdevinci.rebelalliancemissionplanner.controller.dto;

import java.util.List;
import java.util.UUID;

import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Schema;

// Corps JSON reçu par POST /missions : on désigne les éléments par leurs identifiants.
// Les exemples préremplissent Swagger : Han Solo part pour Hoth à bord du Millennium Falcon.
public record CreerMissionDTO(
        @Schema(example = "Évacuation de Hoth") String nom,
        @Schema(example = "ba1ae46a-b58e-381a-8b05-b9173ac051eb") UUID planeteId,
        @Schema(example = "020c6a86-31ae-3556-9fd2-90e8d866ddb8") UUID vaisseauId,
        @ArraySchema(schema = @Schema(example = "5e52980e-7e0b-3e94-bd12-84f0ad8c4ce9")) List<UUID> personnageIds) {
}
