package com.agro.agroplatform.repository;

import com.agro.agroplatform.entity.Territory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TerritoryRepository extends JpaRepository<Territory, Long> {

    boolean existsByName(String name);

    List<Territory> findAllByOrderByCreatedAtDesc();

    List<Territory> findByAssignedOfficersEmailOrderByCreatedAtDesc(String email);

    long countByAssignedOfficersEmail(String email);
}
