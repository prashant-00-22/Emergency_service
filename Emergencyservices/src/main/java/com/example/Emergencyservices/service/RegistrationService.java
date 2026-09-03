package com.example.Emergencyservices.service;

import com.example.Emergencyservices.dto.AmbulanceRegisterRequest;
import com.example.Emergencyservices.dto.HospitalRegisterRequest;
import com.example.Emergencyservices.dto.PatientRegisterRequest;
import com.example.Emergencyservices.model.Ambulance;
import com.example.Emergencyservices.model.Hospital;
import com.example.Emergencyservices.model.Role;
import com.example.Emergencyservices.model.User;
import com.example.Emergencyservices.repository.AmbulanceRepository;
import com.example.Emergencyservices.repository.HospitalRepository;
import com.example.Emergencyservices.repository.UserRepository;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class RegistrationService {

    private static final double DEFAULT_LAT = 28.6139;
    private static final double DEFAULT_LON = 77.2090;

    private final UserRepository userRepository;
    private final HospitalRepository hospitalRepository;
    private final AmbulanceRepository ambulanceRepository;
    private final PasswordEncoder passwordEncoder;
    private final ObjectMapper objectMapper;

    public RegistrationService(UserRepository userRepository,
                               HospitalRepository hospitalRepository,
                               AmbulanceRepository ambulanceRepository,
                               PasswordEncoder passwordEncoder,
                               ObjectMapper objectMapper) {
        this.userRepository = userRepository;
        this.hospitalRepository = hospitalRepository;
        this.ambulanceRepository = ambulanceRepository;
        this.passwordEncoder = passwordEncoder;
        this.objectMapper = objectMapper;
    }

    @Transactional
    public User registerPatient(PatientRegisterRequest req) {
        assertMatch(req.getPassword(), req.getConfirmPassword());
        User user = new User();
        user.setName(trim(req.getFirstName()) + " " + trim(req.getLastName()));
        user.setEmail(req.getEmail().trim().toLowerCase());
        user.setPassword(passwordEncoder.encode(req.getPassword()));
        user.setRole(Role.PATIENT);
        user.setPhone(trimToNull(req.getPhone()));
        user.setDateOfBirth(trimToNull(req.getDateOfBirth()));
        user.setBloodType(trimToNull(req.getBloodType()));
        ensureEmailFree(user.getEmail());
        return userRepository.save(user);
    }

    @Transactional
    public User registerHospital(HospitalRegisterRequest req) {
        assertMatch(req.getPassword(), req.getConfirmPassword());
        String email = req.getEmail().trim().toLowerCase();
        ensureEmailFree(email);

        User user = new User();
        user.setName(trim(req.getHospitalName()));
        user.setEmail(email);
        user.setPassword(passwordEncoder.encode(req.getPassword()));
        user.setRole(Role.HOSPITAL);
        user.setPhone(trimToNull(req.getPhone()));
        userRepository.save(user);

        Hospital hospital = new Hospital();
        hospital.setName(trim(req.getHospitalName()));
        hospital.setLatitude(DEFAULT_LAT);
        hospital.setLongitude(DEFAULT_LON);
        int total = req.getTotalBeds() != null ? req.getTotalBeds() : 0;
        int occ = req.getOccupiedBeds() != null ? req.getOccupiedBeds() : 0;
        hospital.setAvailableBeds(Math.max(0, total - occ));
        hospital.setContactEmail(email);
        hospital.setHospitalType(trimToNull(req.getHospitalType()));
        hospital.setPhone(trimToNull(req.getPhone()));
        hospital.setEmergencyPhone(trimToNull(req.getEmergencyPhone()));
        hospital.setWebsite(trimToNull(req.getWebsite()));
        hospital.setStreetAddress(trim(req.getStreetAddress()));
        hospital.setCity(trim(req.getCity()));
        hospital.setState(trim(req.getState()));
        hospital.setZipCode(trim(req.getZipCode()));
        hospital.setTotalBeds(req.getTotalBeds());
        hospital.setOccupiedBeds(req.getOccupiedBeds());
        hospital.setEmergencyServicesJson(jsonOrNull(req.getEmergencyServices()));
        hospital.setSpecialtiesJson(jsonOrNull(req.getSpecialties()));
        hospital.setInsuranceProvidersJson(jsonOrNull(req.getInsuranceProviders()));
        hospitalRepository.save(hospital);

        return user;
    }

    @Transactional
    public User registerAmbulance(AmbulanceRegisterRequest req) {
        assertMatch(req.getPassword(), req.getConfirmPassword());
        String email = req.getEmail().trim().toLowerCase();
        ensureEmailFree(email);

        User user = new User();
        user.setName(trim(req.getFirstName()) + " " + trim(req.getLastName()));
        user.setEmail(email);
        user.setPassword(passwordEncoder.encode(req.getPassword()));
        user.setRole(Role.AMBULANCE);
        userRepository.save(user);

        Ambulance ambulance = new Ambulance();
        ambulance.setDriverName(user.getName());
        ambulance.setDriverEmail(email);
        ambulance.setLatitude(DEFAULT_LAT);
        ambulance.setLongitude(DEFAULT_LON);
        ambulance.setAvailable(true);
        ambulance.setVehicleNumber(trim(req.getVehicleNumber()));
        ambulance.setVehicleType(trim(req.getVehicleType()));
        ambulance.setVehicleModel(trim(req.getVehicleModel()));
        ambulance.setVehicleYear(trim(req.getYear()));
        ambulance.setServiceCity(trim(req.getServiceCity()));
        ambulance.setServiceState(trim(req.getServiceState()));
        ambulance.setServiceZip(trim(req.getServiceZip()));
        ambulance.setHoursStart(trimToNull(req.getHoursStart()));
        ambulance.setHoursEnd(trimToNull(req.getHoursEnd()));
        ambulance.setCertificationsJson(jsonOrNull(req.getCertifications()));
        ambulance.setEquipmentJson(jsonOrNull(req.getEquipment()));
        ambulance.setCapabilitiesJson(jsonOrNull(req.getCapabilities()));
        ambulanceRepository.save(ambulance);

        return user;
    }

    private void ensureEmailFree(String email) {
        if (userRepository.findByEmail(email).isPresent()) {
            throw new IllegalArgumentException("An account already exists with this email");
        }
    }

    private void assertMatch(String a, String b) {
        if (a == null || !a.equals(b)) {
            throw new IllegalArgumentException("Passwords do not match");
        }
    }

    private String trim(String s) {
        return s == null ? "" : s.trim();
    }

    private String trimToNull(String s) {
        if (s == null) {
            return null;
        }
        String t = s.trim();
        return t.isEmpty() ? null : t;
    }

    private String jsonOrNull(List<String> list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        try {
            return objectMapper.writeValueAsString(list);
        } catch (JsonProcessingException e) {
            throw new IllegalStateException("Unable to serialize list", e);
        }
    }
}
