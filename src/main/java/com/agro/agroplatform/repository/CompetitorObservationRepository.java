package com.agro.agroplatform.repository;

import com.agro.agroplatform.entity.CompetitorObservation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CompetitorObservationRepository extends JpaRepository<CompetitorObservation, Long> {

    List<CompetitorObservation> findAllByOrderByCreatedAtDesc();

    List<CompetitorObservation> findByRecordedByEmailOrderByCreatedAtDesc(String email);

    Optional<CompetitorObservation> findByIdAndRecordedByEmail(Long id, String email);

    long countByRecordedByEmail(String email);
}
