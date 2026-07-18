package com.agro.agroplatform.repository;

import com.agro.agroplatform.entity.Dealer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface DealerRepository extends JpaRepository<Dealer, Long> {

    boolean existsByPhone(String phone);

    List<Dealer> findAllByOrderByCreatedAtDesc();

    List<Dealer> findByCreatedByEmailOrderByCreatedAtDesc(String email);

    Optional<Dealer> findByIdAndCreatedByEmail(Long id, String email);

    long countByCreatedByEmail(String email);
}
