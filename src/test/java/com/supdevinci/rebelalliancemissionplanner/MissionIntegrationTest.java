package com.supdevinci.rebelalliancemissionplanner;

import static com.supdevinci.rebelalliancemissionplanner.support.DonneesDeTest.*;
import static org.hamcrest.Matchers.matchesPattern;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.UUID;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;

@SpringBootTest(properties = "missions.stockage=memoire")
@AutoConfigureMockMvc
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
class MissionIntegrationTest {

    @Autowired
    MockMvc mockMvc;

    private ResultActions creerMission(String nom, UUID vaisseauId, UUID personnageId) throws Exception {
        return mockMvc.perform(post("/missions")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                        { "nom": "%s", "planeteId": "%s", "vaisseauId": "%s", "personnageIds": ["%s"] }
                        """.formatted(nom, HOTH_ID, vaisseauId, personnageId)));
    }

    @Test
    void creerConsulterPuisTerminerUneMission() throws Exception {
        String adresse = creerMission("Évacuation de Hoth", FALCON_ID, HAN_SOLO_ID)
                .andExpect(status().isCreated())
                .andExpect(header().string("Location", matchesPattern("http://localhost/missions/[0-9a-f-]{36}")))
                .andExpect(jsonPath("$.statut").value("PLANIFIEE"))
                .andReturn().getResponse().getHeader("Location");

        mockMvc.perform(get(adresse))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.planete.nom").value("Hoth"))
                .andExpect(jsonPath("$.vaisseau.nom").value("Millennium Falcon"))
                .andExpect(jsonPath("$.equipage[0].nom").value("Han Solo"));

        mockMvc.perform(post(adresse + "/terminer"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.statut").value("TERMINEE"));
    }

    @Test
    void unVaisseauDejaEngageRenvoie409() throws Exception {
        creerMission("Première", FALCON_ID, HAN_SOLO_ID).andExpect(status().isCreated());

        creerMission("Seconde", FALCON_ID, HAN_SOLO_ID)
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.title").value("Vaisseau déjà engagé"));

        mockMvc.perform(get("/missions"))
                .andExpect(jsonPath("$.total").value(1));
    }

    @Test
    void unVaisseauInconnuRenvoie404() throws Exception {
        creerMission("Fantôme", INCONNU_ID, HAN_SOLO_ID)
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.title").value("Élément introuvable"));
    }
}
