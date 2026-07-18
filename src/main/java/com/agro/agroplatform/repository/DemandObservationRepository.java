package com.agro.agroplatform.repository;

import com.agro.agroplatform.entity.DemandObservation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface DemandObservationRepository extends JpaRepository<DemandObservation, Long> {

    List<DemandObservation> findAllByOrderByCreatedAtDesc();

    List<DemandObservation> findByRecordedByEmailOrderByCreatedAtDesc(String email);

    Optional<DemandObservation> findByIdAndRecordedByEmail(Long id, String email);

    long countByRecordedByEmail(String email);
}
