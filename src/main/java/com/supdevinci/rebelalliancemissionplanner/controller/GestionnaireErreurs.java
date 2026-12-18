package com.supdevinci.rebelalliancemissionplanner.controller;

import com.supdevinci.rebelalliancemissionplanner.exception.CatalogueIndisponibleException;
import com.supdevinci.rebelalliancemissionplanner.exception.ElementIntrouvableException;
import com.supdevinci.rebelalliancemissionplanner.exception.EquipageTropNombreuxException;
import com.supdevinci.rebelalliancemissionplanner.exception.MissionException;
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
        return probleme(HttpStatus.BAD_REQUEST, "Mission invalide", e);
    }

    // R1
    @ExceptionHandler(ElementIntrouvableException.class)
    public ProblemDetail elementIntrouvable(ElementIntrouvableException e) {
        return probleme(HttpStatus.NOT_FOUND, "Élément introuvable", e);
    }

    // R2 : la demande elle-même est invalide (trop de monde pour ce vaisseau).
    @ExceptionHandler(EquipageTropNombreuxException.class)
    public ProblemDetail equipageTropNombreux(EquipageTropNombreuxException e) {
        return probleme(HttpStatus.UNPROCESSABLE_CONTENT, "Équipage trop nombreux", e);
    }

    // R3 : la demande est correcte, mais elle entre en conflit avec une mission existante.
    @ExceptionHandler(VaisseauDejaEngageException.class)
    public ProblemDetail vaisseauDejaEngage(VaisseauDejaEngageException e) {
        return probleme(HttpStatus.CONFLICT, "Vaisseau déjà engagé", e);
    }

    // R6 : la demande est correcte, mais les missions en cours l'empêchent.
    @ExceptionHandler(TropDeMissionsEnCoursException.class)
    public ProblemDetail tropDeMissionsEnCours(TropDeMissionsEnCoursException e) {
        return probleme(HttpStatus.CONFLICT, "Trop de missions en cours", e);
    }

    // La cause (adresse, délai dépassé) reste dans le journal : le client ne reçoit que le message métier.
    @ExceptionHandler(CatalogueIndisponibleException.class)
    public ProblemDetail catalogueIndisponible(CatalogueIndisponibleException e) {
        LOG.error("Catalogue indisponible", e);
        ProblemDetail probleme = ProblemDetail.forStatusAndDetail(HttpStatus.SERVICE_UNAVAILABLE, e.getMessage());
        probleme.setTitle("Catalogue indisponible");
        return probleme;
    }

    // Une erreur du client n'est pas une panne : niveau WARN, pas ERROR.
    private ProblemDetail probleme(HttpStatus statut, String titre, MissionException e) {
        LOG.warn("{} : {}", titre, e.getMessage());
        ProblemDetail probleme = ProblemDetail.forStatusAndDetail(statut, e.getMessage());
        probleme.setTitle(titre);
        return probleme;
    }
}
