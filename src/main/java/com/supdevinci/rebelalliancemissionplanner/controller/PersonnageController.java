package com.supdevinci.rebelalliancemissionplanner.controller;

import com.supdevinci.rebelalliancemissionplanner.model.Mission;
import com.supdevinci.rebelalliancemissionplanner.service.MissionService;
import com.supdevinci.rebelalliancemissionplanner.service.PersonnageService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/personnages")
public class PersonngaeController {

    private PersonnageService personnageService;

    public PersonngaeController(PersonnageService personnageService) {return ResponseEntity.ok(personnageService.)}

    @GetMapping
    public List<Mission> listerMissions() { return ResponseEntity.ok(missionService.)
    }
}
