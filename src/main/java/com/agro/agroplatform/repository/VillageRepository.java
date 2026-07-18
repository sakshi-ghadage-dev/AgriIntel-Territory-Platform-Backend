package com.agro.agroplatform.repository;

import com.agro.agroplatform.entity.Village;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface VillageRepository extends JpaRepository<Village, Long> {

    boolean existsByNameAndTerritoryId(String name, Long territoryId);

    List<Village> findAllByOrderByCreatedAtDesc();

    List<Village> findByTerritoryIdOrderByCreatedAtDesc(Long territoryId);

    List<Village> findByTerritoryAssignedOfficersEmailOrderByCreatedAtDesc(String email);

    boolean existsByIdAndTerritoryAssignedOfficersEmail(Long id, String email);

    long countByTerritoryAssignedOfficersEmail(String email);
}
