package com.example.Emergencyservices.repository;

import com.example.Emergencyservices.model.Ambulance;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AmbulanceRepository extends JpaRepository<Ambulance, Long> {

    Optional<Ambulance> findByDriverEmailIgnoreCase(String driverEmail);
}
