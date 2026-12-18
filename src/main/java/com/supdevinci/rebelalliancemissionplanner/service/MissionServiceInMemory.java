package com.supdevinci.rebelalliancemissionplanner.service;

import java.util.List;
import java.util.Optional;
import java.util.Set;

import com.supdevinci.rebelalliancemissionplanner.exception.*;
import com.supdevinci.rebelalliancemissionplanner.helper.PersonnageHelper;
import com.supdevinci.rebelalliancemissionplanner.model.Equipage;
import com.supdevinci.rebelalliancemissionplanner.model.Mission;
import com.supdevinci.rebelalliancemissionplanner.model.Personnage;
import com.supdevinci.rebelalliancemissionplanner.model.Planete;
import com.supdevinci.rebelalliancemissionplanner.enums.StatutMission;
import com.supdevinci.rebelalliancemissionplanner.model.Vaisseau;
import com.supdevinci.rebelalliancemissionplanner.repository.MissionRepository;

import org.springframework.stereotype.Service;

@Service
public class MissionServiceInMemory implements MissionService {

    private static final int MAXIMUM_MISSIONS_PLANIFIER = 2;
    private final MissionRepository missionRepository;
    private final PlaneteService planeteService;
    private final VaisseauService vaisseauService;
    private final PersonnageHelper personnageHelper;

    public MissionServiceInMemory(MissionRepository missionRepository, PlaneteService planeteService,
                                  VaisseauService vaisseauService, PersonnageHelper personnageHelper) {
        this.missionRepository = missionRepository;
        this.planeteService = planeteService;
        this.vaisseauService = vaisseauService;
        this.personnageHelper = personnageHelper;
    }

    @Override
    public List<Mission> trouverTous() {
        return missionRepository.trouverTous();
    }

    @Override
    public Optional<Mission> trouverParId(int id) {
        return missionRepository.trouverParId(id);
    }

    @Override
    public Mission creer(String nom, int planeteId, int vaisseauId, List<Integer> personnageIds) {
        if (nom == null || nom.isBlank())
            throw new MissionInvalideException("Le nom de la mission est obligatoire");
        if (personnageIds == null || personnageIds.isEmpty())
            throw new MissionInvalideException("L'équipage de la mission " + nom + " doit compter au moins un personnage");

        // R6 : on compte les missions en cours (non terminées).
        long missionsEnCours = missionRepository.trouverTous().stream()
                .filter(m -> m.status() != StatutMission.TERMINEE)
                .count();
        if (missionsEnCours >= MAXIMUM_MISSIONS_PLANIFIER)
            throw new MissionPlanifierMaximumException(MAXIMUM_MISSIONS_PLANIFIER);

        Planete planete = planeteService.trouverParId(planeteId);
        Vaisseau vaisseau = vaisseauService.trouverParId(vaisseauId);
        Set<Personnage> personnages = personnageHelper.trouverPersonnages(personnageIds);

        if (personnages.size() > vaisseau.capacitePassagers() + 1)
            throw new EquipageTropNombreuxException(vaisseau, personnages.size());

        if (missionRepository.vaisseauEstEngage(vaisseauId))
            throw new VaisseauDejaEngageException(vaisseau);

        return missionRepository.creer(nom, StatutMission.PLANIFIEE, planete, vaisseau, new Equipage(0, personnages));
    }

    @Override
    public Mission terminer(int id) {
        Mission mission = missionRepository.trouverParId(id)
                .orElseThrow(() -> new ElementIntrouvableException("Mission", id));

        Mission terminee = new Mission(mission.id(), mission.nom(), StatutMission.TERMINEE,
                mission.planete(), mission.vaisseau(), mission.equipage());
        missionRepository.mettreAJour(terminee);
        return terminee;
    }
}
