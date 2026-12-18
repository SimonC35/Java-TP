package com.supdevinci.rebelalliancemissionplanner.repository;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

import com.supdevinci.rebelalliancemissionplanner.model.Equipage;
import com.supdevinci.rebelalliancemissionplanner.model.Mission;
import com.supdevinci.rebelalliancemissionplanner.model.Planete;
import com.supdevinci.rebelalliancemissionplanner.model.StatutMission;
import com.supdevinci.rebelalliancemissionplanner.model.Vaisseau;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Repository;

// Les missions disparaissent au redémarrage de l'application.
@Repository
@ConditionalOnProperty(name = "missions.stockage", havingValue = "memoire")
public class MissionRepositoryMemoire implements MissionRepository {

    private final List<Mission> missions = new CopyOnWriteArrayList<>();
    private final AtomicInteger prochainId = new AtomicInteger(1);

    @Override
    public Mission creer(String nom, StatutMission statut, Planete planete, Vaisseau vaisseau, Equipage equipage) {
        Mission mission = new Mission(prochainId.getAndIncrement(), nom, statut, planete, vaisseau, equipage);
        missions.add(mission);
        return mission;
    }

    @Override
    public void mettreAJour(Mission mission) {
        missions.replaceAll(m -> m.id() == mission.id() ? mission : m);
    }

    @Override
    public List<Mission> trouverTous() {
        return List.copyOf(missions);
    }

    @Override
    public Optional<Mission> trouverParId(int id) {
        return missions.stream().filter(m -> m.id() == id).findFirst();
    }

    @Override
    public boolean vaisseauEstEngage(int vaisseauId) {
        return missions.stream().anyMatch(m -> m.vaisseau().id() == vaisseauId && m.statut() != StatutMission.TERMINEE);
    }
}
