package com.supdevinci.rebelalliancemissionplanner.catalogue;

import java.nio.charset.StandardCharsets;
import java.util.UUID;

// SWAPI numérote ses ressources par type ; on en dérive un UUID stable, que le client SWAPI recalculera à l'identique.
public final class IdentifiantSwapi {

    private IdentifiantSwapi() {
    }

    public static UUID planete(int numeroSwapi) {
        return depuis("planets", numeroSwapi);
    }

    public static UUID vaisseau(int numeroSwapi) {
        return depuis("starships", numeroSwapi);
    }

    public static UUID personnage(int numeroSwapi) {
        return depuis("people", numeroSwapi);
    }

    private static UUID depuis(String ressource, int numeroSwapi) {
        return UUID.nameUUIDFromBytes((ressource + "/" + numeroSwapi).getBytes(StandardCharsets.UTF_8));
    }
}
