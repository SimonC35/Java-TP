package com.supdevinci.rebelalliancemissionplanner.swapi;

import static org.assertj.core.api.Assertions.assertThat;

import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.time.Duration;

import com.sun.net.httpserver.HttpServer;
import com.supdevinci.rebelalliancemissionplanner.repository.VaisseauRepositoryMemoire;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

// Un faux SWAPI local : aucun appel au vrai service.
class VaisseauRepositorySwapiTest {

    // Première page de SWAPI, réduite aux champs utiles.
    private static final String PAGE = """
            { "results": [
              { "name": "CR90 corvette", "passengers": "600", "url": "https://swapi.dev/api/starships/2/" },
              { "name": "Star Destroyer", "passengers": "n/a", "url": "https://swapi.dev/api/starships/3/" },
              { "name": "Sentinel-class landing craft", "passengers": "75", "url": "https://swapi.dev/api/starships/5/" },
              { "name": "Death Star", "passengers": "843,342", "url": "https://swapi.dev/api/starships/9/" },
              { "name": "Millennium Falcon", "passengers": "6", "url": "https://swapi.dev/api/starships/10/" },
              { "name": "Y-wing", "passengers": "0", "url": "https://swapi.dev/api/starships/11/" },
              { "name": "X-wing", "passengers": "0", "url": "https://swapi.dev/api/starships/12/" },
              { "name": "TIE Advanced x1", "passengers": "0", "url": "https://swapi.dev/api/starships/13/" },
              { "name": "Executor", "passengers": "38000", "url": "https://swapi.dev/api/starships/15/" },
              { "name": "Rebel transport", "passengers": "90", "url": "https://swapi.dev/api/starships/17/" }
            ] }
            """;

    private HttpServer serveur;
    private VaisseauRepositorySwapi repository;

    @BeforeEach
    void demarrerFauxSwapi() throws IOException {
        serveur = HttpServer.create(new InetSocketAddress(InetAddress.getLoopbackAddress(), 0), 0);
        serveur.createContext("/starships/", echange -> {
            byte[] corps = PAGE.getBytes(StandardCharsets.UTF_8);
            echange.getResponseHeaders().set("Content-Type", "application/json");
            echange.sendResponseHeaders(200, corps.length);
            echange.getResponseBody().write(corps);
            echange.close();
        });
        serveur.start();
        repository = new VaisseauRepositorySwapi(new ClientSwapi(
                "http://localhost:" + serveur.getAddress().getPort(), Duration.ofSeconds(2), Duration.ofSeconds(2)));
    }

    @AfterEach
    void arreterFauxSwapi() {
        serveur.stop(0);
    }

    @Test
    void swapiEtMemoireDonnentLesMemesVaisseauxAvecLesMemesUuid() {
        assertThat(repository.trouverTous())
                .containsExactlyInAnyOrderElementsOf(new VaisseauRepositoryMemoire().trouverTous());
    }

    @Test
    void unVaisseauDeCapaciteInconnueEstIgnore() {
        assertThat(repository.trouverTous()).noneMatch(vaisseau -> vaisseau.nom().equals("Star Destroyer"));
    }
}
