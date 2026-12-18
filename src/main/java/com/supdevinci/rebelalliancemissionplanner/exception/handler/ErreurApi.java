package com.supdevinci.rebelalliancemissionplanner.exception.handler;

import com.supdevinci.rebelalliancemissionplanner.exception.*;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ErreurApi {

    private static final Logger LOG = LoggerFactory.getLogger(ErreurApi.class);

    @ExceptionHandler(MissionInvalideException.class)
    public ProblemDetail missionInvalide(MissionInvalideException e) {
        LOG.error("Mission invalide : {}", e.getMessage());
        ProblemDetail probleme = ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST, e.getMessage());
        probleme.setTitle("Mission invalide");
        return probleme;
    }

    @ExceptionHandler(ElementIntrouvableException.class)
    public ProblemDetail elementIntrouvable(ElementIntrouvableException e) {
        LOG.error("Element introuvable : {}", e.getMessage());
        ProblemDetail probleme = ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, e.getMessage());
        probleme.setTitle("Élément introuvable");
        return probleme;
    }

    // R2 : la demande elle-même est invalide (trop de monde pour ce vaisseau).
    @ExceptionHandler(EquipageTropNombreuxException.class)
    public ProblemDetail equipageTropNombreux(EquipageTropNombreuxException e) {
        LOG.error("Equipage trop nombreux : {}", e.getMessage());
        ProblemDetail probleme = ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST, e.getMessage());
        probleme.setTitle("Équipage trop nombreux");
        return probleme;
    }

    // R3 : la demande est correcte, mais elle entre en conflit avec une mission existante.
    @ExceptionHandler(VaisseauDejaEngageException.class)
    public ProblemDetail vaisseauDejaEngage(VaisseauDejaEngageException e) {
        LOG.error("Vaisseau deja engage : {}", e.getMessage());
        ProblemDetail probleme = ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT, e.getMessage());
        probleme.setTitle("Vaisseau déjà engagé");
        return probleme;
    }

    // R6 Trop de Mission planifier
    @ExceptionHandler(MissionPlanifierMaximumException.class)
    public ProblemDetail missionPlanifierMaximum(MissionPlanifierMaximumException e) {
        LOG.error("Mission planifier maximum : {}", e.getMessage());
        ProblemDetail probleme = ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST, e.getMessage());
        probleme.setTitle("Mission planifier maximum");
        return probleme;
    }
}
