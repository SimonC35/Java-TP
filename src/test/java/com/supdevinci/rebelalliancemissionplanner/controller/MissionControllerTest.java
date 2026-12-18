package com.supdevinci.rebelalliancemissionplanner.controller;

import static com.supdevinci.rebelalliancemissionplanner.support.DonneesDeTest.*;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

import com.supdevinci.rebelalliancemissionplanner.exception.ElementIntrouvableException;
import com.supdevinci.rebelalliancemissionplanner.exception.EquipageTropNombreuxException;
import com.supdevinci.rebelalliancemissionplanner.exception.TropDeMissionsEnCoursException;
import com.supdevinci.rebelalliancemissionplanner.exception.VaisseauDejaEngageException;
import com.supdevinci.rebelalliancemissionplanner.service.MissionService;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;

// Tranche web : seule la couche web démarre (contrôleur, GestionnaireErreurs, Jackson).
@WebMvcTest(MissionController.class)
class MissionControllerTest {

    @Autowired
    MockMvc mockMvc;

    @MockitoBean
    MissionService service;     // remplace le vrai service par un mock

    private ResultActions envoyerMission(String nom, UUID vaisseauId, List<UUID> personnageIds) throws Exception {
        String equipage = personnageIds.stream().map(id -> "\"" + id + "\"").collect(Collectors.joining(", "));
        return mockMvc.perform(post("/missions")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                        { "nom": "%s", "planeteId": "%s", "vaisseauId": "%s", "personnageIds": [%s] }
                        """.formatted(nom, HOTH_ID, vaisseauId, equipage)));
    }

    @Test
    void listerLesMissions() throws Exception {
        when(service.trouverTous()).thenReturn(List.of(EVACUATION));

        mockMvc.perform(get("/missions"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.total").value(1))
                .andExpect(jsonPath("$.elements.length()").value(1))
                .andExpect(jsonPath("$.elements[0].id").value(EVACUATION_ID.toString()))
                .andExpect(jsonPath("$.elements[0].nom").value("Évacuation de Hoth"));
    }

    @Test
    void consulterUneMissionRenvoieLesNoms() throws Exception {
        when(service.trouverParId(EVACUATION_ID)).thenReturn(Optional.of(EVACUATION));

        mockMvc.perform(get("/missions/{id}", EVACUATION_ID))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.statut").value("PLANIFIEE"))
                .andExpect(jsonPath("$.planete.nom").value("Hoth"))
                .andExpect(jsonPath("$.vaisseau.nom").value("Millennium Falcon"))
                .andExpect(jsonPath("$.equipage[0].nom").value("Han Solo"));

        verify(service).trouverParId(EVACUATION_ID);    // le bon service a été appelé
        verify(service, never()).trouverTous();         // et pas l'autre
    }

    @Test
    void creerUneMissionRenvoie201EtSonAdresse() throws Exception {
        when(service.creer("Évacuation de Hoth", HOTH_ID, FALCON_ID, List.of(HAN_SOLO_ID))).thenReturn(EVACUATION);

        envoyerMission("Évacuation de Hoth", FALCON_ID, List.of(HAN_SOLO_ID))
                .andExpect(status().isCreated())
                .andExpect(header().string("Location", "http://localhost/missions/" + EVACUATION_ID));
    }

    @Test
    void terminerUneMission() throws Exception {
        when(service.terminer(EVACUATION_ID)).thenReturn(EVACUATION_TERMINEE);

        mockMvc.perform(post("/missions/{id}/terminer", EVACUATION_ID))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.statut").value("TERMINEE"));
    }

    @Test
    void consulterUneMissionInconnueRenvoie404() throws Exception {
        when(service.trouverParId(INCONNU_ID)).thenReturn(Optional.empty());

        mockMvc.perform(get("/missions/{id}", INCONNU_ID))
                .andExpect(status().isNotFound());
    }

    @Test
    void consulterAvecUnIdentifiantQuiNEstPasUnUuidRenvoie400() throws Exception {
        mockMvc.perform(get("/missions/1"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void terminerUneMissionInconnueRenvoie404() throws Exception {
        when(service.terminer(INCONNU_ID)).thenThrow(new ElementIntrouvableException("Mission", INCONNU_ID));

        mockMvc.perform(post("/missions/{id}/terminer", INCONNU_ID))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(404))
                .andExpect(jsonPath("$.detail").value("Mission introuvable : vérifiez l'identifiant envoyé."));
    }

    @Test
    void unVaisseauDejaEngageRenvoie409() throws Exception {
        when(service.creer("Seconde", HOTH_ID, FALCON_ID, List.of(CHEWBACCA_ID)))
                .thenThrow(new VaisseauDejaEngageException(FALCON));

        envoyerMission("Seconde", FALCON_ID, List.of(CHEWBACCA_ID))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.status").value(409))
                .andExpect(jsonPath("$.detail").value(
                        "Ce vaisseau est déjà engagé sur une autre mission : choisissez-en un autre ou attendez qu'elle soit terminée."));
    }

    @Test
    void tropDeMissionsEnCoursRenvoie409() throws Exception {
        when(service.creer("Cinquième", HOTH_ID, FALCON_ID, List.of(CHEWBACCA_ID)))
                .thenThrow(new TropDeMissionsEnCoursException(4));

        envoyerMission("Cinquième", FALCON_ID, List.of(CHEWBACCA_ID))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.title").value("Trop de missions en cours"))
                .andExpect(jsonPath("$.detail").value(
                        "Le nombre maximum de missions en cours est atteint : terminez-en une avant d'en créer une nouvelle."));
    }

    @Test
    void unEquipageTropNombreuxRenvoie422() throws Exception {
        when(service.creer("À deux", HOTH_ID, XWING_ID, List.of(LUKE_ID, WEDGE_ID)))
                .thenThrow(new EquipageTropNombreuxException(XWING, 2));

        envoyerMission("À deux", XWING_ID, List.of(LUKE_ID, WEDGE_ID))
                .andExpect(status().isUnprocessableContent())
                .andExpect(jsonPath("$.title").value("Équipage trop nombreux"));
    }
}
