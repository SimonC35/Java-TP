package com.supdevinci.rebelalliancemissionplanner.swapi;

import java.time.Duration;
import java.util.List;

import com.supdevinci.rebelalliancemissionplanner.exception.CatalogueIndisponibleException;
import com.supdevinci.rebelalliancemissionplanner.swapi.dto.PageVaisseauxSwapi;
import com.supdevinci.rebelalliancemissionplanner.swapi.dto.VaisseauSwapi;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;

// Dialogue HTTP avec SWAPI : adresse, délais d'attente et pannes.
@Component
@ConditionalOnProperty(name = "vaisseaux.source", havingValue = "swapi")
public class ClientSwapi {

    private final RestClient swapi;

    public ClientSwapi(@Value("${swapi.url}") String url,
                       @Value("${swapi.delai-connexion}") Duration delaiConnexion,
                       @Value("${swapi.delai-lecture}") Duration delaiLecture) {
        SimpleClientHttpRequestFactory requetes = new SimpleClientHttpRequestFactory();
        requetes.setConnectTimeout(delaiConnexion);
        requetes.setReadTimeout(delaiLecture);
        this.swapi = RestClient.builder().baseUrl(url).requestFactory(requetes).build();
    }

    // La première page suffit.
    public List<VaisseauSwapi> lireVaisseaux() {
        try {
            return swapi.get().uri("/starships/").retrieve().body(PageVaisseauxSwapi.class).results();
        } catch (RestClientException e) {
            throw new CatalogueIndisponibleException("vaisseaux", e);
        }
    }
}
