package com.example.Emergencyservices.controller;

import com.example.Emergencyservices.model.SosRequest;
import com.example.Emergencyservices.service.SosService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/sos")
@CrossOrigin(origins = "*")
public class SosController {

    private final SosService sosService;

    @Autowired
    public SosController(SosService sosService) {
        this.sosService = sosService;
    }

    @GetMapping("/request/{id}")
    public ResponseEntity<?> getSos(@PathVariable Long id) {
        return sosService.findById(id)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/request")
    public ResponseEntity<?> createSos(@RequestBody SosRequestDTO request) {
        try {
            SosRequest sosRequest = sosService.createSos(request.getLatitude(), request.getLongitude());
            return ResponseEntity.ok(sosRequest);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    // DTO class
    public static class SosRequestDTO {
        private double latitude;
        private double longitude;

        // Default constructor
        public SosRequestDTO() {}

        // Constructor
        public SosRequestDTO(double latitude, double longitude) {
            this.latitude = latitude;
            this.longitude = longitude;
        }

        // Getters and Setters
        public double getLatitude() {
            return latitude;
        }

        public void setLatitude(double latitude) {
            this.latitude = latitude;
        }

        public double getLongitude() {
            return longitude;
        }

        public void setLongitude(double longitude) {
            this.longitude = longitude;
        }
    }
}
