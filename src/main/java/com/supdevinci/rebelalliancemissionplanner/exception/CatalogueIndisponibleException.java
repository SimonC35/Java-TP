package com.supdevinci.rebelalliancemissionplanner.exception;

// La source du catalogue ne répond pas (ou mal) : ce n'est pas un élément introuvable.
public class CatalogueIndisponibleException extends MissionException {

    public CatalogueIndisponibleException(String catalogue, Throwable cause) {
        super("Le catalogue des " + catalogue + " est momentanément indisponible, réessayez plus tard", cause);
    }
}
