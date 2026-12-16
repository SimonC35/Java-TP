package com.supdevinci.rebelalliancemissionplanner.exception;

// Une information obligatoire de la mission est absente (nom ou équipage vide).
public class MissionInvalideException extends MissionException {

    public MissionInvalideException(String message) {
        super(message);
    }
}
