package com.supdevinci.rebelalliancemissionplanner.swapi;

import java.util.Optional;

import com.supdevinci.rebelalliancemissionplanner.catalogue.IdentifiantSwapi;
import com.supdevinci.rebelalliancemissionplanner.model.Vaisseau;
import com.supdevinci.rebelalliancemissionplanner.swapi.dto.VaisseauSwapi;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

// Seul endroit qui traduit un vaisseau de SWAPI vers notre modèle.
final class ConvertisseurVaisseau {

    private static final Logger LOG = LoggerFactory.getLogger(ConvertisseurVaisseau.class);

    private ConvertisseurVaisseau() {
    }

    static Optional<Vaisseau> convertir(VaisseauSwapi vaisseau) {
        try {
            return Optional.of(new Vaisseau(IdentifiantSwapi.vaisseau(numero(vaisseau.url())), vaisseau.name(),
                    capacite(vaisseau.passengers())));
        } catch (NumberFormatException e) {
            LOG.warn("Vaisseau SWAPI ignoré, capacité inconnue : {} ({})", vaisseau.name(), vaisseau.passengers());
            return Optional.empty();
        }
    }

    private static int numero(String url) {
        String[] morceaux = url.split("/");
        return Integer.parseInt(morceaux[morceaux.length - 1]);
    }

    private static int capacite(String passagers) {
        return Integer.parseInt(passagers.replace(",", ""));
    }
}
