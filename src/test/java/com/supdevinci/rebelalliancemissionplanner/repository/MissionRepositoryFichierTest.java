package com.supdevinci.rebelalliancemissionplanner.repository;

import static com.supdevinci.rebelalliancemissionplanner.mock.MissionMock.*;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.nio.file.Files;
import java.nio.file.Path;

import com.supdevinci.rebelalliancemissionplanner.enums.StatutMission;
import com.supdevinci.rebelalliancemissionplanner.model.Equipage;
import com.supdevinci.rebelalliancemissionplanner.model.Mission;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import tools.jackson.databind.json.JsonMapper;

class MissionRepositoryFichierTest {

    private static final Equipage EQUIPAGE_HAN = new Equipage(0, EQUIPAGE.personnages());

    @TempDir
    Path dossier;

    private Path fichier;

    @BeforeEach
    void preparerLeChemin() {
        fichier = dossier.resolve("data/missions.json");
    }

    private MissionRepository demarrer() {
        return new MissionRepositoryFichier(fichier, new JsonMapper(), new PlaneteRepositoryInMemory(),
                new VaisseauRepositoryInMemory(), new PersonnageRepositoryInMemory());
    }

    @Test
    void fichierAbsentPuisCreeALaPremiereEcriture() {
        MissionRepository missions = demarrer();

        assertThat(missions.trouverTous()).isEmpty();
        assertThat(fichier).doesNotExist();

        missions.creer("Evacuation de Hoth", StatutMission.PLANIFIEE, HOTH, FALCON, EQUIPAGE_HAN);

        assertThat(fichier).exists();
    }

    @Test
    void lesMissionsSurviventAuRedemarrage() {
        Mission premiere = demarrer().creer("Premiere", StatutMission.PLANIFIEE, HOTH, FALCON, EQUIPAGE_HAN);

        MissionRepository apresRedemarrage = demarrer();

        assertThat(apresRedemarrage.trouverTous()).containsExactly(premiere);
        assertThat(apresRedemarrage.trouverParId(premiere.id())).contains(premiere);
        assertThat(apresRedemarrage.vaisseauEstEngage(FALCON_ID)).isTrue();
        assertThat(apresRedemarrage.vaisseauEstEngage(XWING_ID)).isFalse();

        Mission seconde = apresRedemarrage.creer("Seconde", StatutMission.PLANIFIEE, HOTH, XWING, EQUIPAGE_HAN);
        assertThat(seconde.id()).isNotEqualTo(premiere.id());
    }

    @Test
    void uneMissionTermineeLeResteApresRedemarrage() {
        Mission mission = demarrer().creer("Evacuation de Hoth", StatutMission.PLANIFIEE, HOTH, FALCON, EQUIPAGE_HAN);
        demarrer().mettreAJour(new Mission(mission.id(), mission.nom(), StatutMission.TERMINEE,
                mission.planete(), mission.vaisseau(), mission.equipage()));

        assertThat(demarrer().trouverParId(mission.id()).orElseThrow().status()).isEqualTo(StatutMission.TERMINEE);
        assertThat(demarrer().vaisseauEstEngage(FALCON_ID)).isFalse();
    }

    @Test
    void unFichierCorrompuIndiqueSonChemin() throws Exception {
        Files.createDirectories(fichier.getParent());
        Files.writeString(fichier, "pas du json");

        assertThatThrownBy(() -> demarrer().trouverTous())
                .isInstanceOf(IllegalStateException.class)
                .hasMessageContaining(fichier.toString());
    }
}
