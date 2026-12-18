package com.supdevinci.rebelalliancemissionplanner.service;

import static com.supdevinci.rebelalliancemissionplanner.support.DonneesDeTest.*;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import java.util.UUID;

import com.supdevinci.rebelalliancemissionplanner.exception.ElementIntrouvableException;
import com.supdevinci.rebelalliancemissionplanner.exception.EquipageTropNombreuxException;
import com.supdevinci.rebelalliancemissionplanner.exception.MissionInvalideException;
import com.supdevinci.rebelalliancemissionplanner.exception.TropDeMissionsEnCoursException;
import com.supdevinci.rebelalliancemissionplanner.exception.VaisseauDejaEngageException;
import com.supdevinci.rebelalliancemissionplanner.model.Mission;
import com.supdevinci.rebelalliancemissionplanner.model.Personnage;
import com.supdevinci.rebelalliancemissionplanner.model.StatutMission;
import com.supdevinci.rebelalliancemissionplanner.repository.MissionRepositoryMemoire;
import com.supdevinci.rebelalliancemissionplanner.repository.PersonnageRepositoryMemoire;
import com.supdevinci.rebelalliancemissionplanner.repository.PlaneteRepositoryMemoire;
import com.supdevinci.rebelalliancemissionplanner.repository.VaisseauRepositoryMemoire;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

// Tests des règles métier, sans démarrer Spring.
class MissionServiceTest {

    private final MissionService service = new MissionService(
            new MissionRepositoryMemoire(),
            new PlaneteService(new PlaneteRepositoryMemoire()),
            new VaisseauService(new VaisseauRepositoryMemoire()),
            new PersonnageService(new PersonnageRepositoryMemoire()));

    @Test
    void creeRetrouveEtListeUneMissionValide() {
        Mission mission = service.creer("Évacuation de Hoth", HOTH_ID, FALCON_ID,
                List.of(CHEWBACCA_ID, HAN_SOLO_ID));

        assertThat(mission.nom()).isEqualTo("Évacuation de Hoth");
        assertThat(mission.planete().nom()).isEqualTo("Hoth");
        assertThat(mission.vaisseau().nom()).isEqualTo("Millennium Falcon");
        assertThat(mission.equipage().personnages())
                .extracting(Personnage::nom)
                .containsExactlyInAnyOrder("Chewbacca", "Han Solo");
        assertThat(service.trouverParId(mission.id())).contains(mission);
        assertThat(service.trouverTous()).containsExactly(mission);
    }

    @Test
    void missionInconnue() {
        assertThat(service.trouverParId(INCONNU_ID)).isEmpty();
    }

    // R1 : tous les éléments doivent exister dans le catalogue.

    @Test
    void refuseUnePlaneteInexistante() {
        assertThatThrownBy(() -> service.creer("Mission", INCONNU_ID, FALCON_ID, List.of(HAN_SOLO_ID)))
                .isInstanceOf(ElementIntrouvableException.class)
                .hasMessageContaining("Planète")
                .hasMessageContaining(INCONNU_ID.toString());
        assertThat(service.trouverTous()).isEmpty();
    }

    @Test
    void refuseUnVaisseauInexistant() {
        assertThatThrownBy(() -> service.creer("Mission", HOTH_ID, INCONNU_ID, List.of(HAN_SOLO_ID)))
                .isInstanceOf(ElementIntrouvableException.class)
                .hasMessageContaining("Vaisseau")
                .hasMessageContaining(INCONNU_ID.toString());
        assertThat(service.trouverTous()).isEmpty();
    }

    @Test
    void refuseUnMembreDEquipageInexistant() {
        assertThatThrownBy(() -> service.creer("Mission", HOTH_ID, FALCON_ID, List.of(HAN_SOLO_ID, INCONNU_ID)))
                .isInstanceOf(ElementIntrouvableException.class)
                .hasMessageContaining("Personnage")
                .hasMessageContaining(INCONNU_ID.toString());
        assertThat(service.trouverTous()).isEmpty();
    }

    // R2 : un pilote + les passagers, donc capacité + 1 personnes au maximum.

    @Test
    void accepteUnEquipageDeCapacitePlusUn() {
        // Millennium Falcon : 6 passagers + 1 pilote = 7.
        Mission mission = service.creer("Falcon plein", HOTH_ID, FALCON_ID,
                List.of(LUKE_ID, LEIA_ID, BIGGS_ID, CHEWBACCA_ID, HAN_SOLO_ID, WEDGE_ID, PORKINS_ID));

        assertThat(mission.equipage().personnages()).hasSize(7);
    }

    @Test
    void refuseUnEquipageDeCapacitePlusDeux() {
        assertThatThrownBy(() -> service.creer("Falcon trop plein", HOTH_ID, FALCON_ID,
                List.of(LUKE_ID, LEIA_ID, BIGGS_ID, CHEWBACCA_ID, HAN_SOLO_ID, WEDGE_ID, PORKINS_ID, LANDO_ID)))
                .isInstanceOf(EquipageTropNombreuxException.class)
                .hasMessageContaining("Millennium Falcon");
        assertThat(service.trouverTous()).isEmpty();
    }

    @Test
    void leXwingAccepteSeulementLePilote() {
        assertThatThrownBy(() -> service.creer("À deux", HOTH_ID, XWING_ID, List.of(LUKE_ID, WEDGE_ID)))
                .isInstanceOf(EquipageTropNombreuxException.class);

        // Le refus n'a pas engagé le vaisseau : le pilote seul peut partir.
        Mission mission = service.creer("En solo", HOTH_ID, XWING_ID, List.of(LUKE_ID));
        assertThat(service.trouverTous()).containsExactly(mission);
    }

    // R3 : un vaisseau ne peut pas être engagé sur deux missions.

    @Test
    void refuseUnVaisseauDejaEngage() {
        Mission premiere = service.creer("Première", HOTH_ID, FALCON_ID, List.of(HAN_SOLO_ID));

        assertThatThrownBy(() -> service.creer("Seconde", HOTH_ID, FALCON_ID, List.of(CHEWBACCA_ID)))
                .isInstanceOf(VaisseauDejaEngageException.class)
                .hasMessageContaining("Millennium Falcon");
        assertThat(service.trouverTous()).containsExactly(premiere);
    }

    @Test
    void accepteDeuxMissionsAvecDesVaisseauxDifferents() {
        Mission premiere = service.creer("Première", HOTH_ID, FALCON_ID, List.of(HAN_SOLO_ID));
        Mission seconde = service.creer("Seconde", HOTH_ID, XWING_ID, List.of(LUKE_ID));

        assertThat(service.trouverTous()).containsExactly(premiere, seconde);
    }

    // Une mission est toujours valide : un nom et un équipage non vides.

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {" ", "   "})
    void refuseUnNomVideSansEngagerLeVaisseau(String nom) {
        assertThatThrownBy(() -> service.creer(nom, HOTH_ID, FALCON_ID, List.of(HAN_SOLO_ID)))
                .isInstanceOf(MissionInvalideException.class)
                .hasMessageContaining("nom");

        Mission mission = service.creer("Mission", HOTH_ID, FALCON_ID, List.of(HAN_SOLO_ID));
        assertThat(service.trouverTous()).containsExactly(mission);
    }

    @ParameterizedTest
    @NullAndEmptySource
    void refuseUnEquipageVideSansEngagerLeVaisseau(List<UUID> personnageIds) {
        assertThatThrownBy(() -> service.creer("Mission", HOTH_ID, FALCON_ID, personnageIds))
                .isInstanceOf(MissionInvalideException.class)
                .hasMessageContaining("au moins un personnage");

        Mission mission = service.creer("Mission", HOTH_ID, FALCON_ID, List.of(HAN_SOLO_ID));
        assertThat(service.trouverTous()).containsExactly(mission);
    }

    // R5 : une mission créée est planifiée, le client ne choisit pas son statut.

    @Test
    void uneNouvelleMissionEstPlanifiee() {
        Mission mission = service.creer("Évacuation de Hoth", HOTH_ID, FALCON_ID, List.of(HAN_SOLO_ID));

        assertThat(mission.statut()).isEqualTo(StatutMission.PLANIFIEE);
    }

    @Test
    void terminerUneMissionChangeSonStatut() {
        Mission mission = service.creer("Évacuation de Hoth", HOTH_ID, FALCON_ID, List.of(HAN_SOLO_ID));

        Mission terminee = service.terminer(mission.id());

        assertThat(terminee.statut()).isEqualTo(StatutMission.TERMINEE);
        assertThat(service.trouverParId(mission.id())).contains(terminee);
    }

    @Test
    void terminerUneMissionInconnueEstRefuse() {
        assertThatThrownBy(() -> service.terminer(INCONNU_ID))
                .isInstanceOf(ElementIntrouvableException.class)
                .hasMessageContaining("Mission");
    }

    // R3 + R5 : une mission terminée libère son vaisseau.

    @Test
    void unVaisseauLibereParUneMissionTermineePeutRepartir() {
        Mission premiere = service.creer("Première", HOTH_ID, FALCON_ID, List.of(HAN_SOLO_ID));
        service.terminer(premiere.id());

        Mission seconde = service.creer("Seconde", HOTH_ID, FALCON_ID, List.of(CHEWBACCA_ID));

        assertThat(seconde.vaisseau().nom()).isEqualTo("Millennium Falcon");
    }

    // R6 : quatre missions en cours au maximum.

    @Test
    void refuseUneCinquiemeMissionEnCours() {
        creerQuatreMissionsEnCours();

        assertThatThrownBy(() -> service.creer("Cinquième", HOTH_ID, FALCON_ID, List.of(CHEWBACCA_ID)))
                .isInstanceOf(TropDeMissionsEnCoursException.class)
                .hasMessageContaining("4 au maximum");
        assertThat(service.trouverTous()).hasSize(4);
    }

    @Test
    void uneMissionTermineeLibereUnePlace() {
        Mission premiere = creerQuatreMissionsEnCours();
        service.terminer(premiere.id());

        Mission cinquieme = service.creer("Cinquième", HOTH_ID, FALCON_ID, List.of(CHEWBACCA_ID));

        assertThat(service.trouverTous()).hasSize(5).contains(cinquieme);
    }

    private Mission creerQuatreMissionsEnCours() {
        Mission premiere = service.creer("Première", HOTH_ID, FALCON_ID, List.of(HAN_SOLO_ID));
        service.creer("Deuxième", HOTH_ID, XWING_ID, List.of(LUKE_ID));
        service.creer("Troisième", HOTH_ID, TRANSPORT_ID, List.of(LEIA_ID));
        service.creer("Quatrième", HOTH_ID, ETOILE_NOIRE_ID, List.of(BIGGS_ID));
        return premiere;
    }
}
