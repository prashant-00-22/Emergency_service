package com.example.Emergencyservices.repository;

import com.example.Emergencyservices.model.SosRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SosRepository extends JpaRepository<SosRequest, Long> {
}
