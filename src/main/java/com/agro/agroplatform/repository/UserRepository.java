package com.agro.agroplatform.repository;

import com.agro.agroplatform.entity.User;
import com.agro.agroplatform.enums.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByEmail(String email);

    boolean existsByEmail(String email);

    boolean existsByPhone(String phone);

    List<User> findByRole(Role role);

    List<User> findByRoleOrderByCreatedAtDesc(Role role);

    Optional<User> findByIdAndRole(Long id, Role role);

    long countByRole(Role role);

    long countByRoleAndActive(Role role, boolean active);

}
