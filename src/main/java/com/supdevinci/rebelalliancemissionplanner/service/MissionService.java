package com.supdevinci.rebelalliancemissionplanner.service;

import com.supdevinci.rebelalliancemissionplanner.model.Mission;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public interface MissionService {

    List<Mission> findAll();

    Optional<Mission> findById(int id);
}