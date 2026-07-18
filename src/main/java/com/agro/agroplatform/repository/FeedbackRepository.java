package com.agro.agroplatform.repository;

import com.agro.agroplatform.entity.Feedback;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface FeedbackRepository extends JpaRepository<Feedback, Long> {

    List<Feedback> findAllByOrderByCreatedAtDesc();

    List<Feedback> findByRecordedByEmailOrderByCreatedAtDesc(String email);

    Optional<Feedback> findByIdAndRecordedByEmail(Long id, String email);

    long countByRecordedByEmail(String email);
}
