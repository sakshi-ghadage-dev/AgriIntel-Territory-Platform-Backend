package com.agro.agroplatform.repository;

import com.agro.agroplatform.entity.FollowUp;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface FollowUpRepository extends JpaRepository<FollowUp, Long> {

    List<FollowUp> findAllByOrderByDueDateAscCreatedAtDesc();

    List<FollowUp> findByAssignedToEmailOrderByDueDateAscCreatedAtDesc(String email);

    List<FollowUp> findByAssignedToEmailAndStatusOrderByDueDateAscCreatedAtDesc(String email, String status);

    List<FollowUp> findByAssignedToEmailAndDueDateBeforeAndStatusNotOrderByDueDateAsc(
            String email,
            LocalDate dueDate,
            String status
    );

    Optional<FollowUp> findByIdAndAssignedToEmail(Long id, String email);

    long countByStatus(String status);

    long countByAssignedToEmailAndStatus(String email, String status);

    long countByAssignedToEmailAndDueDateBeforeAndStatusNot(String email, LocalDate dueDate, String status);
}
