package com.supdevinci.rebelalliancemissionplanner.controller;

import com.supdevinci.rebelalliancemissionplanner.exception.CatalogueIndisponibleException;
import com.supdevinci.rebelalliancemissionplanner.exception.ElementIntrouvableException;
import com.supdevinci.rebelalliancemissionplanner.exception.EquipageTropNombreuxException;
import com.supdevinci.rebelalliancemissionplanner.exception.MissionInvalideException;
import com.supdevinci.rebelalliancemissionplanner.exception.TropDeMissionsEnCoursException;
import com.supdevinci.rebelalliancemissionplanner.exception.VaisseauDejaEngageException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

// Traduit chaque erreur métier en réponse HTTP au format ProblemDetail (RFC 9457).
@RestControllerAdvice
public class GestionnaireErreurs {

    private static final Logger LOG = LoggerFactory.getLogger(GestionnaireErreurs.class);

    @ExceptionHandler(MissionInvalideException.class)
    public ProblemDetail missionInvalide(MissionInvalideException e) {
        LOG.error(e.getMessage());
        return probleme(HttpStatus.BAD_REQUEST, "Mission invalide",
                "Une mission doit avoir un nom et au moins un membre d'équipage.");
    }

    // R1
    @ExceptionHandler(ElementIntrouvableException.class)
    public ProblemDetail elementIntrouvable(ElementIntrouvableException e) {
        LOG.error(e.getMessage());
        return probleme(HttpStatus.NOT_FOUND, "Élément introuvable",
                e.type() + " introuvable : vérifiez l'identifiant envoyé.");
    }

    // R2 : la demande elle-même est invalide (trop de monde pour ce vaisseau).
    @ExceptionHandler(EquipageTropNombreuxException.class)
    public ProblemDetail equipageTropNombreux(EquipageTropNombreuxException e) {
        LOG.error(e.getMessage());
        return probleme(HttpStatus.UNPROCESSABLE_CONTENT, "Équipage trop nombreux",
                "L'équipage dépasse la capacité du vaisseau : réduisez-le ou choisissez un vaisseau plus grand.");
    }

    // R3 : la demande est correcte, mais elle entre en conflit avec une mission existante.
    @ExceptionHandler(VaisseauDejaEngageException.class)
    public ProblemDetail vaisseauDejaEngage(VaisseauDejaEngageException e) {
        LOG.error(e.getMessage());
        return probleme(HttpStatus.CONFLICT, "Vaisseau déjà engagé",
                "Ce vaisseau est déjà engagé sur une autre mission : choisissez-en un autre ou attendez qu'elle soit terminée.");
    }

    // R6 : la demande est correcte, mais les missions en cours l'empêchent.
    @ExceptionHandler(TropDeMissionsEnCoursException.class)
    public ProblemDetail tropDeMissionsEnCours(TropDeMissionsEnCoursException e) {
        LOG.error(e.getMessage());
        return probleme(HttpStatus.CONFLICT, "Trop de missions en cours",
                "Le nombre maximum de missions en cours est atteint : terminez-en une avant d'en créer une nouvelle.");
    }

    // La cause (adresse, délai dépassé) reste dans les logs.
    @ExceptionHandler(CatalogueIndisponibleException.class)
    public ProblemDetail catalogueIndisponible(CatalogueIndisponibleException e) {
        LOG.error("Catalogue indisponible", e);
        return probleme(HttpStatus.SERVICE_UNAVAILABLE, "Catalogue indisponible",
                "Le catalogue est momentanément indisponible : réessayez dans quelques instants.");
    }

    // Le client sait quoi corriger, sans identifiant ni détail technique : ceux-ci restent dans les logs.
    private ProblemDetail probleme(HttpStatus statut, String titre, String detail) {
        ProblemDetail probleme = ProblemDetail.forStatusAndDetail(statut, detail);
        probleme.setTitle(titre);
        return probleme;
    }
}
