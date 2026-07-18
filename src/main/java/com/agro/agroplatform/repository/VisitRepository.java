package com.agro.agroplatform.repository;

import com.agro.agroplatform.entity.Visit;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface VisitRepository extends JpaRepository<Visit, Long> {

    List<Visit> findAllByOrderByVisitDateDescCreatedAtDesc();

    List<Visit> findByVisitedByEmailOrderByVisitDateDescCreatedAtDesc(String email);

    Optional<Visit> findByIdAndVisitedByEmail(Long id, String email);

    List<Visit> findByVisitedByEmailAndVisitDateOrderByCreatedAtDesc(String email, LocalDate visitDate);

    long countByVisitedByEmail(String email);

    long countByVisitedByEmailAndVisitDate(String email, LocalDate visitDate);
}
