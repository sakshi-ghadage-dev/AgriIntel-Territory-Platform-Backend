package com.agro.agroplatform.repository;

import com.agro.agroplatform.entity.Farmer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface FarmerRepository extends JpaRepository<Farmer, Long> {

    boolean existsByPhone(String phone);

    List<Farmer> findAllByOrderByCreatedAtDesc();

    List<Farmer> findByCreatedByEmailOrderByCreatedAtDesc(String email);

    Optional<Farmer> findByIdAndCreatedByEmail(Long id, String email);

    long countByCreatedByEmail(String email);
}
