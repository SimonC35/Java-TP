package com.supdevinci.rebelalliancemissionplanner.controller;

import com.supdevinci.rebelalliancemissionplanner.exception.ElementIntrouvableException;
import com.supdevinci.rebelalliancemissionplanner.exception.MissionInvalideException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ErreurAPI {

    private static final Logger LOG = LoggerFactory.getLogger(ErreurAPI.class);

    @ExceptionHandler(MissionInvalideException.class)
    public ProblemDetail missionInvalide(MissionInvalideException e) {
        LOG.error("Mission Invalide : ",e.getMessage());
        ProblemDetail probleme = ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST, e.getMessage());
        probleme.setTitle("Mission invalide");
        return probleme;
    }

    @ExceptionHandler(ElementIntrouvableException.class)
    public ProblemDetail elementIntrouvable(ElementIntrouvableException e) {
        LOG.error("Element introuvable : ",e.getMessage());
        ProblemDetail probleme = ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, e.getMessage());
        probleme.setTitle("Élément introuvable");
        return probleme;
    }
}
