package com.supdevinci.rebelalliancemissionplanner.repository;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Set;

import com.supdevinci.rebelalliancemissionplanner.model.Equipage;
import com.supdevinci.rebelalliancemissionplanner.model.Mission;
import com.supdevinci.rebelalliancemissionplanner.model.Personnage;
import com.supdevinci.rebelalliancemissionplanner.model.Planete;
import com.supdevinci.rebelalliancemissionplanner.enums.StatutMission;
import com.supdevinci.rebelalliancemissionplanner.model.Vaisseau;

import org.junit.jupiter.api.Test;

class MissionRepositoryInMemoryTest {

    private final MissionRepository missions = new MissionRepositoryInMemory();

    // Les éléments sont désignés par leurs identifiants dans le catalogue.
    private final Planete hoth = new PlaneteRepositoryInMemory().trouverParId(4).orElseThrow();
    private final Vaisseau falcon = new VaisseauRepositoryInMemory().trouverParId(10).orElseThrow();
    private final Vaisseau xwing = new VaisseauRepositoryInMemory().trouverParId(12).orElseThrow();
    private final Personnage hanSolo = new PersonnageRepositoryInMemory().trouverParId(14).orElseThrow();
    private final Equipage equipage = new Equipage(1, Set.of(hanSolo));

    @Test
    void creeUneMission() {
        Mission mission = missions.creer("Evacuation de Hoth", StatutMission.PLANIFIEE, hoth, falcon, equipage);

        assertThat(mission.nom()).isEqualTo("Evacuation de Hoth");
        assertThat(mission.planete()).isEqualTo(hoth);
        assertThat(mission.vaisseau()).isEqualTo(falcon);
        assertThat(mission.equipage()).isEqualTo(equipage);
    }

    @Test
    void retrouveEtListeLesMissions() {
        Mission premiere = missions.creer("Premiere", StatutMission.PLANIFIEE, hoth, falcon, equipage);
        Mission seconde = missions.creer("Seconde", StatutMission.PLANIFIEE, hoth, xwing, equipage);

        assertThat(premiere.id()).isNotEqualTo(seconde.id());
        assertThat(missions.trouverParId(seconde.id())).contains(seconde);
        assertThat(missions.trouverTous()).containsExactly(premiere, seconde);
    }

    @Test
    void missionInconnue() {
        assertThat(missions.trouverParId(999)).isEmpty();
    }

    @Test
    void indiqueSiUnVaisseauEstDejaEngage() {
        missions.creer("Evacuation de Hoth", StatutMission.PLANIFIEE, hoth, falcon, equipage);

        assertThat(missions.vaisseauEstEngage(falcon.id())).isTrue();
        assertThat(missions.vaisseauEstEngage(xwing.id())).isFalse();
    }

    @Test
    void uneMissionTermineeLibereSonVaisseau() {
        Mission mission = missions.creer("Evacuation de Hoth", StatutMission.PLANIFIEE, hoth, falcon, equipage);

        missions.mettreAJour(new Mission(mission.id(), mission.nom(), StatutMission.TERMINEE,
                mission.planete(), mission.vaisseau(), mission.equipage()));

        assertThat(missions.vaisseauEstEngage(falcon.id())).isFalse();
    }
}
