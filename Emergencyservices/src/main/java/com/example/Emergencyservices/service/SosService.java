package com.example.Emergencyservices.service;

import com.example.Emergencyservices.model.Ambulance;
import com.example.Emergencyservices.model.Hospital;
import com.example.Emergencyservices.model.SosRequest;
import com.example.Emergencyservices.model.SosStatus;
import com.example.Emergencyservices.repository.AmbulanceRepository;
import com.example.Emergencyservices.repository.HospitalRepository;
import com.example.Emergencyservices.repository.SosRepository;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;

@Service
public class SosService {

    private final AmbulanceRepository ambulanceRepository;
    private final HospitalRepository hospitalRepository;
    private final SosRepository sosRepository;

    public SosService(AmbulanceRepository ambulanceRepository,
                      HospitalRepository hospitalRepository,
                      SosRepository sosRepository) {
        this.ambulanceRepository = ambulanceRepository;
        this.hospitalRepository = hospitalRepository;
        this.sosRepository = sosRepository;
    }

    /** Patient triggers SOS; remains PENDING until an ambulance crew accepts. */
    public SosRequest createSos(double lat, double lon) {
        SosRequest sosRequest = new SosRequest(lat, lon, SosStatus.PENDING, null, null);
        return sosRepository.save(sosRequest);
    }

    public List<SosRequest> listPendingRequests() {
        return sosRepository.findByStatusOrderByIdAsc(SosStatus.PENDING);
    }

    public SosRequest acceptRequest(Long id) {
        SosRequest request = sosRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("SOS request not found"));

        if (request.getStatus() != SosStatus.PENDING) {
            throw new RuntimeException("SOS request is not pending");
        }

        double lat = request.getLatitude();
        double lon = request.getLongitude();

        List<Ambulance> availableAmbulances = getOrCreateAvailableAmbulances(lat, lon);
        if (availableAmbulances.isEmpty()) {
            throw new RuntimeException("No ambulance available");
        }

        Ambulance selectedAmbulance = availableAmbulances.stream()
            .min(Comparator.comparing(amb -> calculateDistance(lat, lon, amb.getLatitude(), amb.getLongitude())))
            .orElseThrow(() -> new RuntimeException("No ambulance available"));

        Long ambulanceId = selectedAmbulance.getId();
        selectedAmbulance.setAvailable(false);
        ambulanceRepository.save(selectedAmbulance);

        List<Hospital> availableHospitals = getOrCreateAvailableHospitals(lat, lon);
        if (availableHospitals.isEmpty()) {
            throw new RuntimeException("No hospital available");
        }

        Hospital selectedHospital = availableHospitals.stream()
            .min(Comparator.comparing(h -> calculateDistance(lat, lon, h.getLatitude(), h.getLongitude())))
            .orElseThrow(() -> new RuntimeException("No hospital available"));

        Long hospitalId = selectedHospital.getId();
        selectedHospital.setAvailableBeds(Math.max(0, selectedHospital.getAvailableBeds() - 1));
        hospitalRepository.save(selectedHospital);

        request.setAmbulanceId(ambulanceId);
        request.setHospitalId(hospitalId);
        request.setStatus(SosStatus.ACCEPTED);
        return sosRepository.save(request);
    }

    public List<SosRequest> listIncomingForHospital(Long hospitalId) {
        return sosRepository.findByHospitalIdAndStatusOrderByIdDesc(hospitalId, SosStatus.ACCEPTED);
    }

    public Optional<SosRequest> findById(Long id) {
        return sosRepository.findById(id);
    }

    private List<Ambulance> getOrCreateAvailableAmbulances(double lat, double lon) {
        List<Ambulance> availableAmbulances = availableAmbulanceList();

        if (!availableAmbulances.isEmpty()) {
            return availableAmbulances;
        }

        Ambulance fallbackAmbulance = new Ambulance("Auto-Dispatcher", lat, lon, true);
        ambulanceRepository.save(fallbackAmbulance);

        return availableAmbulanceList();
    }

    private List<Ambulance> availableAmbulanceList() {
        return ambulanceRepository.findAll().stream()
            .filter(Ambulance::isAvailable)
            .toList();
    }

    private List<Hospital> getOrCreateAvailableHospitals(double lat, double lon) {
        List<Hospital> availableHospitals = hospitalRepository.findAll().stream()
            .filter(h -> h.getAvailableBeds() > 0)
            .toList();

        if (!availableHospitals.isEmpty()) {
            return availableHospitals;
        }

        Hospital fallbackHospital = new Hospital("Auto-Assigned Hospital", lat, lon, 25);
        hospitalRepository.save(fallbackHospital);

        return hospitalRepository.findAll().stream()
            .filter(h -> h.getAvailableBeds() > 0)
            .toList();
    }

    private double calculateDistance(double lat1, double lon1, double lat2, double lon2) {
        double dLat = lat1 - lat2;
        double dLon = lon1 - lon2;
        return Math.sqrt((dLat * dLat) + (dLon * dLon));
    }
}
