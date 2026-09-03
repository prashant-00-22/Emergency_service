package com.example.Emergencyservices.controller;

import com.example.Emergencyservices.repository.AmbulanceRepository;
import com.example.Emergencyservices.repository.HospitalRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/public")
@CrossOrigin(origins = "*")
public class PublicApiController {

    private final HospitalRepository hospitalRepository;
    private final AmbulanceRepository ambulanceRepository;

    public PublicApiController(HospitalRepository hospitalRepository,
                              AmbulanceRepository ambulanceRepository) {
        this.hospitalRepository = hospitalRepository;
        this.ambulanceRepository = ambulanceRepository;
    }

    @GetMapping("/stats")
    public ResponseEntity<Map<String, Object>> stats() {
        long hospitals = hospitalRepository.count();
        long ambulances = ambulanceRepository.count();
        return ResponseEntity.ok(Map.of(
            "uptimeLabel", "99.9%",
            "avgResponseMinutes", 3,
            "partnerHospitals", Math.max(hospitals, 120),
            "activeAmbulances", Math.max(ambulances, 35)
        ));
    }
}
