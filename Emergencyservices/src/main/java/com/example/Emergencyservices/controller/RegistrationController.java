package com.example.Emergencyservices.controller;

import com.example.Emergencyservices.dto.AmbulanceRegisterRequest;
import com.example.Emergencyservices.dto.HospitalRegisterRequest;
import com.example.Emergencyservices.dto.PatientRegisterRequest;
import com.example.Emergencyservices.model.User;
import com.example.Emergencyservices.service.RegistrationService;
import com.example.Emergencyservices.util.ApiRole;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class RegistrationController {

    private final RegistrationService registrationService;

    public RegistrationController(RegistrationService registrationService) {
        this.registrationService = registrationService;
    }

    @PostMapping("/register/patient")
    public ResponseEntity<Map<String, Object>> registerPatient(@Valid @RequestBody PatientRegisterRequest request) {
        User user = registrationService.registerPatient(request);
        return ResponseEntity.ok(Map.of(
            "message", "Patient account created",
            "email", user.getEmail(),
            "role", ApiRole.toApiString(user.getRole())
        ));
    }

    @PostMapping("/register/hospital")
    public ResponseEntity<Map<String, Object>> registerHospital(@Valid @RequestBody HospitalRegisterRequest request) {
        User user = registrationService.registerHospital(request);
        return ResponseEntity.ok(Map.of(
            "message", "Hospital account created",
            "email", user.getEmail(),
            "role", ApiRole.toApiString(user.getRole())
        ));
    }

    @PostMapping("/register/ambulance")
    public ResponseEntity<Map<String, Object>> registerAmbulance(@Valid @RequestBody AmbulanceRegisterRequest request) {
        User user = registrationService.registerAmbulance(request);
        return ResponseEntity.ok(Map.of(
            "message", "Ambulance account created",
            "email", user.getEmail(),
            "role", ApiRole.toApiString(user.getRole())
        ));
    }
}
