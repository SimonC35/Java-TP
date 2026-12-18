package com.supdevinci.rebelalliancemissionplanner.repository;

import static com.supdevinci.rebelalliancemissionplanner.mock.MissionMock.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.supdevinci.rebelalliancemissionplanner.model.Mission;
import com.supdevinci.rebelalliancemissionplanner.enums.StatutMission;

import org.junit.jupiter.api.Test;

class MissionRepositoryInMemoryTest {

    private final MissionRepository missions = new MissionRepositoryInMemory();

    @Test
    void creeUneMission() {
        Mission mission = missions.creer("Evacuation de Hoth", StatutMission.PLANIFIEE, HOTH, FALCON, EQUIPAGE);

        assertThat(mission.nom()).isEqualTo("Evacuation de Hoth");
        assertThat(mission.planete()).isEqualTo(HOTH);
        assertThat(mission.vaisseau()).isEqualTo(FALCON);
        assertThat(mission.equipage()).isEqualTo(EQUIPAGE);
    }

    @Test
    void retrouveEtListeLesMissions() {
        Mission premiere = missions.creer("Premiere", StatutMission.PLANIFIEE, HOTH, FALCON, EQUIPAGE);
        Mission seconde = missions.creer("Seconde", StatutMission.PLANIFIEE, HOTH, XWING, EQUIPAGE);

        assertThat(premiere.id()).isNotEqualTo(seconde.id());
        assertThat(missions.trouverParId(seconde.id())).contains(seconde);
        assertThat(missions.trouverTous()).containsExactly(premiere, seconde);
    }

    @Test
    void missionInconnue() {
        assertThat(missions.trouverParId(INCONNU_ID)).isEmpty();
    }

    @Test
    void indiqueSiUnVaisseauEstDejaEngage() {
        missions.creer("Evacuation de Hoth", StatutMission.PLANIFIEE, HOTH, FALCON, EQUIPAGE);

        assertThat(missions.vaisseauEstEngage(FALCON.id())).isTrue();
        assertThat(missions.vaisseauEstEngage(XWING.id())).isFalse();
    }

    @Test
    void uneMissionTermineeLibereSonVaisseau() {
        Mission mission = missions.creer("Evacuation de Hoth", StatutMission.PLANIFIEE, HOTH, FALCON, EQUIPAGE);

        missions.mettreAJour(new Mission(mission.id(), mission.nom(), StatutMission.TERMINEE,
                mission.planete(), mission.vaisseau(), mission.equipage()));

        assertThat(missions.vaisseauEstEngage(FALCON.id())).isFalse();
    }
}
