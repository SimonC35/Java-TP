package com.supdevinci.rebelalliancemissionplanner.swapi;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import com.supdevinci.rebelalliancemissionplanner.catalogue.IdentifiantSwapi;
import com.supdevinci.rebelalliancemissionplanner.exception.CatalogueIndisponibleException;
import com.supdevinci.rebelalliancemissionplanner.model.Vaisseau;
import com.supdevinci.rebelalliancemissionplanner.repository.VaisseauRepository;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.stereotype.Repository;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;

// Les vaisseaux viennent de la première page de SWAPI, relue à chaque demande.
@Repository
@ConditionalOnProperty(name = "vaisseaux.source", havingValue = "swapi")
public class VaisseauRepositorySwapi implements VaisseauRepository {

    private static final Logger LOG = LoggerFactory.getLogger(VaisseauRepositorySwapi.class);

    private final RestClient swapi;

    public VaisseauRepositorySwapi(@Value("${swapi.url}") String url,
                                   @Value("${swapi.delai-connexion}") Duration delaiConnexion,
                                   @Value("${swapi.delai-lecture}") Duration delaiLecture) {
        SimpleClientHttpRequestFactory requetes = new SimpleClientHttpRequestFactory();
        requetes.setConnectTimeout(delaiConnexion);
        requetes.setReadTimeout(delaiLecture);
        this.swapi = RestClient.builder().baseUrl(url).requestFactory(requetes).build();
    }

    @Override
    public List<Vaisseau> trouverTous() {
        PageVaisseauxSwapi page;
        try {
            page = swapi.get().uri("/starships/").retrieve().body(PageVaisseauxSwapi.class);
        } catch (RestClientException e) {
            throw new CatalogueIndisponibleException("vaisseaux", e);
        }

        List<Vaisseau> vaisseaux = new ArrayList<>();
        for (VaisseauSwapi vaisseauSwapi : page.results()) {
            try {
                vaisseaux.add(convertir(vaisseauSwapi));
            } catch (NumberFormatException e) {
                LOG.warn("Vaisseau SWAPI ignoré, capacité inconnue : {} ({})", vaisseauSwapi.name(), vaisseauSwapi.passengers());
            }
        }
        return vaisseaux;
    }

    @Override
    public Optional<Vaisseau> trouverParId(UUID id) {
        return trouverTous().stream().filter(vaisseau -> vaisseau.id().equals(id)).findFirst();
    }

    // Seul endroit qui traduit SWAPI vers notre modèle.
    // "843,342" devient 843342 ; "n/a" ou "unknown" font échouer parseInt et le vaisseau est ignoré.
    private Vaisseau convertir(VaisseauSwapi vaisseauSwapi) {
        // L'url finit par le numéro du vaisseau : https://swapi.dev/api/starships/10/
        String[] morceaux = vaisseauSwapi.url().split("/");
        int numero = Integer.parseInt(morceaux[morceaux.length - 1]);
        int capacite = Integer.parseInt(vaisseauSwapi.passengers().replace(",", ""));
        return new Vaisseau(IdentifiantSwapi.vaisseau(numero), vaisseauSwapi.name(), capacite);
    }
}
