package com.example.Emergencyservices.controller;

import com.example.Emergencyservices.dto.UpdateBedsRequest;
import com.example.Emergencyservices.service.HospitalPortalService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/hospital")
@CrossOrigin(origins = "*")
public class HospitalApiController {

    private final HospitalPortalService hospitalPortalService;

    public HospitalApiController(HospitalPortalService hospitalPortalService) {
        this.hospitalPortalService = hospitalPortalService;
    }

    @PostMapping("/updateBeds")
    public ResponseEntity<?> updateBeds(Authentication authentication,
                                         @Valid @RequestBody UpdateBedsRequest request) {
        try {
            String email = authentication.getName();
            Map<String, Object> body = hospitalPortalService.updateAvailableBeds(email, request.getAvailableBeds());
            return ResponseEntity.ok(body);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    @GetMapping("/incoming")
    public ResponseEntity<?> incoming(Authentication authentication) {
        try {
            List<Map<String, Object>> list = hospitalPortalService.incomingPatients(authentication.getName());
            return ResponseEntity.ok(Map.of("incomingPatients", list));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }
}
