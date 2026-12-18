package com.supdevinci.rebelalliancemissionplanner.service;

import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;

import com.supdevinci.rebelalliancemissionplanner.exception.ElementIntrouvableException;
import com.supdevinci.rebelalliancemissionplanner.exception.EquipageTropNombreuxException;
import com.supdevinci.rebelalliancemissionplanner.exception.MissionInvalideException;
import com.supdevinci.rebelalliancemissionplanner.exception.TropDeMissionsEnCoursException;
import com.supdevinci.rebelalliancemissionplanner.exception.VaisseauDejaEngageException;
import com.supdevinci.rebelalliancemissionplanner.model.Equipage;
import com.supdevinci.rebelalliancemissionplanner.model.Mission;
import com.supdevinci.rebelalliancemissionplanner.model.Personnage;
import com.supdevinci.rebelalliancemissionplanner.model.Planete;
import com.supdevinci.rebelalliancemissionplanner.model.StatutMission;
import com.supdevinci.rebelalliancemissionplanner.model.Vaisseau;
import com.supdevinci.rebelalliancemissionplanner.repository.MissionRepository;

import org.springframework.stereotype.Service;

// Toutes les règles métier d'une mission (R1 à R6) sont vérifiées ici, avant l'enregistrement.
@Service
public class MissionService {

    private static final int MAXIMUM_MISSIONS_EN_COURS = 4;

    private final MissionRepository missionRepository;
    private final PlaneteService planeteService;
    private final VaisseauService vaisseauService;
    private final PersonnageService personnageService;

    public MissionService(MissionRepository missionRepository, PlaneteService planeteService,
            VaisseauService vaisseauService, PersonnageService personnageService) {
        this.missionRepository = missionRepository;
        this.planeteService = planeteService;
        this.vaisseauService = vaisseauService;
        this.personnageService = personnageService;
    }

    public List<Mission> trouverTous() {
        return missionRepository.trouverTous();
    }

    public Optional<Mission> trouverParId(UUID id) {
        return missionRepository.trouverParId(id);
    }

    public Mission creer(String nom, UUID planeteId, UUID vaisseauId, List<UUID> personnageIds) {
        verifierInformationsObligatoires(nom, personnageIds);
        verifierPlaceDisponible();

        Planete planete = planeteService.trouverParId(planeteId);
        Vaisseau vaisseau = vaisseauService.trouverParId(vaisseauId);
        Set<Personnage> personnages = personnageService.trouverParIds(personnageIds);
        verifierVaisseauDisponible(vaisseau, personnages);

        return missionRepository.creer(nom, StatutMission.PLANIFIEE, planete, vaisseau, new Equipage(personnages));
    }

    public Mission terminer(UUID id) {
        Mission mission = missionRepository.trouverParId(id)
                .orElseThrow(() -> new ElementIntrouvableException("Mission", id));

        Mission terminee = new Mission(mission.id(), mission.nom(), StatutMission.TERMINEE,
                mission.planete(), mission.vaisseau(), mission.equipage());
        missionRepository.mettreAJour(terminee);
        return terminee;
    }

    private void verifierInformationsObligatoires(String nom, List<UUID> personnageIds) {
        if (nom == null || nom.isBlank()) {
            throw new MissionInvalideException("Le nom de la mission est obligatoire");
        }
        if (personnageIds == null || personnageIds.isEmpty()) {
            throw new MissionInvalideException(
                    "L'équipage de la mission " + nom + " doit compter au moins un personnage");
        }
    }

    // R6 : une mission en cours est une mission non terminée.
    private void verifierPlaceDisponible() {
        long missionsEnCours = missionRepository.trouverTous().stream()
                .filter(mission -> mission.statut() != StatutMission.TERMINEE)
                .count();
        if (missionsEnCours >= MAXIMUM_MISSIONS_EN_COURS) {
            throw new TropDeMissionsEnCoursException(MAXIMUM_MISSIONS_EN_COURS);
        }
    }

    // R2 : un pilote + les passagers ; R3 : un vaisseau ne part que sur une mission à la fois.
    private void verifierVaisseauDisponible(Vaisseau vaisseau, Set<Personnage> personnages) {
        if (personnages.size() > vaisseau.capacitePassagers() + 1) {
            throw new EquipageTropNombreuxException(vaisseau, personnages.size());
        }
        if (missionRepository.vaisseauEstEngage(vaisseau.id())) {
            throw new VaisseauDejaEngageException(vaisseau);
        }
    }
}
