package com.supdevinci.rebelalliancemissionplanner.repository;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

import com.supdevinci.rebelalliancemissionplanner.enums.StatutMission;
import com.supdevinci.rebelalliancemissionplanner.model.Equipage;
import com.supdevinci.rebelalliancemissionplanner.model.Mission;
import com.supdevinci.rebelalliancemissionplanner.model.Personnage;
import com.supdevinci.rebelalliancemissionplanner.model.Planete;
import com.supdevinci.rebelalliancemissionplanner.model.Vaisseau;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Repository;
import tools.jackson.core.JacksonException;
import tools.jackson.databind.json.JsonMapper;

@Repository
@ConditionalOnProperty(name = "missions.stockage", havingValue = "fichier")
public class MissionRepositoryFichier implements MissionRepository {

    private final Path fichier;
    private final JsonMapper jsonMapper;
    private final PlaneteRepository planeteRepository;
    private final VaisseauRepository vaisseauRepository;
    private final PersonnageRepository personnageRepository;

    public MissionRepositoryFichier(@Value("${missions.fichier}") Path fichier, JsonMapper jsonMapper,
                                    PlaneteRepository planeteRepository, VaisseauRepository vaisseauRepository,
                                    PersonnageRepository personnageRepository) {
        this.fichier = fichier.toAbsolutePath();
        this.jsonMapper = jsonMapper;
        this.planeteRepository = planeteRepository;
        this.vaisseauRepository = vaisseauRepository;
        this.personnageRepository = personnageRepository;
    }

    @Override
    public synchronized Mission creer(String nom, StatutMission status, Planete planete, Vaisseau vaisseau,
                                      Equipage equipage) {
        List<MissionFichier> missions = new ArrayList<>(lire());
        int id = missions.stream().mapToInt(MissionFichier::id).max().orElse(0) + 1;
        Mission mission = new Mission(id, nom, status, planete, vaisseau, equipage);
        missions.add(MissionFichier.depuis(mission));
        ecrire(missions);
        return mission;
    }

    @Override
    public synchronized void mettreAJour(Mission mission) {
        List<MissionFichier> missions = new ArrayList<>(lire());
        missions.replaceAll(m -> m.id() == mission.id() ? MissionFichier.depuis(mission) : m);
        ecrire(missions);
    }

    @Override
    public synchronized List<Mission> trouverTous() {
        return lire().stream().map(this::versMission).toList();
    }

    @Override
    public synchronized Optional<Mission> trouverParId(int id) {
        return lire().stream().filter(m -> m.id() == id).findFirst().map(this::versMission);
    }

    @Override
    public synchronized boolean vaisseauEstEngage(int vaisseauId) {
        return lire().stream().anyMatch(m -> m.vaisseauId() == vaisseauId && m.status() != StatutMission.TERMINEE);
    }

    private List<MissionFichier> lire() {
        if (Files.notExists(fichier))
            return List.of();
        try {
            return List.of(jsonMapper.readValue(Files.readAllBytes(fichier), MissionFichier[].class));
        } catch (IOException e) {
            throw new UncheckedIOException("Lecture impossible du fichier des missions : " + fichier, e);
        } catch (JacksonException e) {
            throw new IllegalStateException("Fichier des missions illisible : " + fichier, e);
        }
    }

    private void ecrire(List<MissionFichier> missions) {
        Path temporaire = fichier.resolveSibling(fichier.getFileName() + ".tmp");
        try {
            Files.createDirectories(fichier.getParent());
            Files.write(temporaire, jsonMapper.writerWithDefaultPrettyPrinter().writeValueAsBytes(missions));
            Files.move(temporaire, fichier, StandardCopyOption.REPLACE_EXISTING);
        } catch (IOException e) {
            throw new UncheckedIOException("Écriture impossible du fichier des missions : " + fichier, e);
        }
    }

    private Mission versMission(MissionFichier mission) {
        Planete planete = planeteRepository.trouverParId(mission.planeteId())
                .orElseThrow(() -> absentDuCatalogue(mission, "planète", mission.planeteId()));
        Vaisseau vaisseau = vaisseauRepository.trouverParId(mission.vaisseauId())
                .orElseThrow(() -> absentDuCatalogue(mission, "vaisseau", mission.vaisseauId()));
        Set<Personnage> personnages = mission.personnageIds().stream()
                .map(id -> personnageRepository.trouverParId(id)
                        .orElseThrow(() -> absentDuCatalogue(mission, "personnage", id)))
                .collect(Collectors.toSet());
        return new Mission(mission.id(), mission.nom(), mission.status(), planete, vaisseau,
                new Equipage(0, personnages));
    }

    private IllegalStateException absentDuCatalogue(MissionFichier mission, String type, int id) {
        return new IllegalStateException("Mission " + mission.id() + " du fichier " + fichier + " : "
                + type + " " + id + " absent du catalogue");
    }
}
