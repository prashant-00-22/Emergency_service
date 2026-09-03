package com.example.Emergencyservices.controller;

import com.example.Emergencyservices.model.SosRequest;
import com.example.Emergencyservices.service.SosService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/ambulance")
@CrossOrigin(origins = "*")
public class AmbulanceApiController {

    private final SosService sosService;

    public AmbulanceApiController(SosService sosService) {
        this.sosService = sosService;
    }

    @GetMapping("/requests")
    public ResponseEntity<List<SosRequest>> listPending() {
        return ResponseEntity.ok(sosService.listPendingRequests());
    }

    @PostMapping("/accept/{id}")
    public ResponseEntity<?> accept(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(sosService.acceptRequest(id));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }
}
