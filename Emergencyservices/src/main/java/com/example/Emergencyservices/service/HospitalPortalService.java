package com.example.Emergencyservices.service;

import com.example.Emergencyservices.model.Hospital;
import com.example.Emergencyservices.model.SosRequest;
import com.example.Emergencyservices.repository.HospitalRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class HospitalPortalService {

    private final HospitalRepository hospitalRepository;
    private final SosService sosService;

    public HospitalPortalService(HospitalRepository hospitalRepository, SosService sosService) {
        this.hospitalRepository = hospitalRepository;
        this.sosService = sosService;
    }

    public Hospital resolveForUserEmail(String email) {
        return hospitalRepository.findByContactEmailIgnoreCase(email)
            .orElseThrow(() -> new IllegalArgumentException("No hospital profile is linked to this account"));
    }

    @Transactional
    public Map<String, Object> updateAvailableBeds(String hospitalUserEmail, int availableBeds) {
        Hospital hospital = resolveForUserEmail(hospitalUserEmail);
        hospital.setAvailableBeds(availableBeds);
        hospitalRepository.save(hospital);

        List<Map<String, Object>> incoming = sosService.listIncomingForHospital(hospital.getId()).stream()
            .map(this::toPatientSummary)
            .collect(Collectors.toList());

        Map<String, Object> body = new HashMap<>();
        body.put("success", true);
        body.put("hospitalId", hospital.getId());
        body.put("availableBeds", hospital.getAvailableBeds());
        body.put("incomingPatients", incoming);
        return body;
    }

    public List<Map<String, Object>> incomingPatients(String hospitalUserEmail) {
        Hospital hospital = resolveForUserEmail(hospitalUserEmail);
        return sosService.listIncomingForHospital(hospital.getId()).stream()
            .map(this::toPatientSummary)
            .collect(Collectors.toList());
    }

    private Map<String, Object> toPatientSummary(SosRequest r) {
        Map<String, Object> m = new HashMap<>();
        m.put("requestId", r.getId());
        m.put("latitude", r.getLatitude());
        m.put("longitude", r.getLongitude());
        m.put("status", r.getStatus() != null ? r.getStatus().name() : null);
        m.put("ambulanceId", r.getAmbulanceId());
        return m;
    }
}
