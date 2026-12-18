package com.supdevinci.rebelalliancemissionplanner.controller;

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
import java.util.Set;

import com.supdevinci.rebelalliancemissionplanner.exception.ElementIntrouvableException;
import com.supdevinci.rebelalliancemissionplanner.exception.VaisseauDejaEngageException;
import com.supdevinci.rebelalliancemissionplanner.model.Equipage;
import com.supdevinci.rebelalliancemissionplanner.model.Mission;
import com.supdevinci.rebelalliancemissionplanner.model.Personnage;
import com.supdevinci.rebelalliancemissionplanner.model.Planete;
import com.supdevinci.rebelalliancemissionplanner.model.StatutMission;
import com.supdevinci.rebelalliancemissionplanner.model.Vaisseau;
import com.supdevinci.rebelalliancemissionplanner.service.MissionService;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

// Tranche web : seule la couche web démarre (contrôleur, ErreurApi, Jackson).
@WebMvcTest(MissionController.class)
class MissionControllerTest {

    @Autowired
    MockMvc mockMvc;

    @MockitoBean
    MissionService service;     // remplace le vrai service par un mock

    private final Planete hoth = new Planete(4, "Hoth");
    private final Vaisseau falcon = new Vaisseau(10, "Millennium Falcon", 6);
    private final Equipage equipage = new Equipage(0, Set.of(new Personnage(14, "Han Solo")));
    private final Mission evacuation = new Mission(1, "Evacuation de Hoth", StatutMission.PLANIFIEE,
            hoth, falcon, equipage);


    @Test
    void listerLesMissions() throws Exception {
        when(service.trouverTous()).thenReturn(List.of(evacuation));

        mockMvc.perform(get("/missions"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.total").value(1))
                .andExpect(jsonPath("$.elements.length()").value(1))
                .andExpect(jsonPath("$.elements[0].nom").value("Evacuation de Hoth"));
    }

    @Test
    void consulterUneMissionRenvoieLesNoms() throws Exception {
        when(service.trouverParId(1)).thenReturn(Optional.of(evacuation));

        mockMvc.perform(get("/missions/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("PLANIFIEE"))
                .andExpect(jsonPath("$.planete.nom").value("Hoth"))
                .andExpect(jsonPath("$.vaisseau.nom").value("Millennium Falcon"))
                .andExpect(jsonPath("$.equipage[0].nom").value("Han Solo"));

        verify(service).trouverParId(1);        // le bon service a été appelé
        verify(service, never()).trouverTous(); // et pas l'autre
    }

    @Test
    void creerUneMissionRenvoie201EtSonAdresse() throws Exception {
        when(service.creer("Evacuation de Hoth", 4, 10, List.of(14))).thenReturn(evacuation);

        mockMvc.perform(post("/missions")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                { "nom": "Evacuation de Hoth", "planeteId": 4, "vaisseauId": 10, "personnageIds": [14] }
                                """))
                .andExpect(status().isCreated())                                       // 201
                .andExpect(header().string("Location", "http://localhost/missions/1"));
    }

    @Test
    void terminerUneMission() throws Exception {
        Mission terminee = new Mission(1, "Evacuation de Hoth", StatutMission.TERMINEE, hoth, falcon, equipage);
        when(service.terminer(1)).thenReturn(terminee);

        mockMvc.perform(post("/missions/1/terminer"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("TERMINEE"));
    }


    @Test
    void consulterUneMissionInconnueRenvoie404() throws Exception {
        when(service.trouverParId(99)).thenReturn(Optional.empty());

        mockMvc.perform(get("/missions/99"))
                .andExpect(status().isNotFound());
    }

    @Test
    void terminerUneMissionInconnueRenvoie404() throws Exception {
        when(service.terminer(99)).thenThrow(new ElementIntrouvableException("Mission", 99));

        mockMvc.perform(post("/missions/99/terminer"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(404))
                .andExpect(jsonPath("$.detail").value("Mission introuvable : aucun élément avec l'identifiant 99"));
    }

    @Test
    void unVaisseauDejaEngageRenvoie409() throws Exception {
        when(service.creer("Seconde", 4, 10, List.of(13))).thenThrow(new VaisseauDejaEngageException(falcon));

        mockMvc.perform(post("/missions")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                { "nom": "Seconde", "planeteId": 4, "vaisseauId": 10, "personnageIds": [13] }
                                """))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.status").value(409))
                .andExpect(jsonPath("$.detail").value(
                        "Le vaisseau Millennium Falcon (id 10) est déjà engagé sur une autre mission"));
    }
}
