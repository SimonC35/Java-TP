package com.supdevinci.rebelalliancemissionplanner.controller;

import com.supdevinci.rebelalliancemissionplanner.model.Mission;
import com.supdevinci.rebelalliancemissionplanner.service.MissionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/missions")
public class MissionController {

    private final MissionService missionService;

    public MissionController(MissionService missionService) {
        this.missionService = missionService;
    }

    @GetMapping
    public ResponseEntity<List<Mission>> trouverTous() {
        return ResponseEntity.ok(missionService.trouverTous());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Mission> trouverParId(@PathVariable int id) {
        return ResponseEntity.of(missionService.trouverParId(id));
    }
}
