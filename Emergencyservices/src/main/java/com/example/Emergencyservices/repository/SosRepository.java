package com.example.Emergencyservices.repository;

import com.example.Emergencyservices.model.SosRequest;
import com.example.Emergencyservices.model.SosStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SosRepository extends JpaRepository<SosRequest, Long> {

    List<SosRequest> findByStatusOrderByIdAsc(SosStatus status);

    List<SosRequest> findByHospitalIdAndStatusOrderByIdDesc(Long hospitalId, SosStatus status);
}
