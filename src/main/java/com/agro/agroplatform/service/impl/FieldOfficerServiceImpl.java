package com.agro.agroplatform.service.impl;

import com.agro.agroplatform.dto.request.OfficerRequest;
import com.agro.agroplatform.dto.request.OfficerUpdateRequest;
import com.agro.agroplatform.dto.request.ResetPasswordRequest;
import com.agro.agroplatform.dto.response.OfficerResponse;
import com.agro.agroplatform.entity.User;
import com.agro.agroplatform.enums.Role;
import com.agro.agroplatform.exception.DuplicateResourceException;
import com.agro.agroplatform.exception.ResourceNotFoundException;
import com.agro.agroplatform.repository.UserRepository;
import com.agro.agroplatform.service.FieldOfficerService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class FieldOfficerServiceImpl implements FieldOfficerService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public List<OfficerResponse> getAllOfficers() {
        return userRepository.findByRoleOrderByCreatedAtDesc(Role.FIELD_OFFICER)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public OfficerResponse createOfficer(OfficerRequest request) {
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new DuplicateResourceException("Email already exists.");
        }

        if (userRepository.existsByPhone(request.getPhone())) {
            throw new DuplicateResourceException("Phone number already exists.");
        }

        User officer = User.builder()
                .name(request.getName())
                .email(request.getEmail())
                .phone(request.getPhone())
                .password(passwordEncoder.encode(request.getPassword()))
                .role(Role.FIELD_OFFICER)
                .active(true)
                .build();

        return mapToResponse(userRepository.save(officer));
    }

    @Override
    public OfficerResponse updateOfficer(Long id, OfficerUpdateRequest request) {
        User officer = getOfficerOrThrow(id);

        userRepository.findByEmail(request.getEmail())
                .filter(existingUser -> !existingUser.getId().equals(id))
                .ifPresent(existingUser -> {
                    throw new DuplicateResourceException("Email already exists.");
                });

        if (!officer.getPhone().equals(request.getPhone()) && userRepository.existsByPhone(request.getPhone())) {
            throw new DuplicateResourceException("Phone number already exists.");
        }

        officer.setName(request.getName());
        officer.setEmail(request.getEmail());
        officer.setPhone(request.getPhone());

        return mapToResponse(userRepository.save(officer));
    }

    @Override
    public OfficerResponse deactivateOfficer(Long id) {
        User officer = getOfficerOrThrow(id);
        officer.setActive(false);
        return mapToResponse(userRepository.save(officer));
    }

    @Override
    public OfficerResponse activateOfficer(Long id) {
        User officer = getOfficerOrThrow(id);
        officer.setActive(true);
        return mapToResponse(userRepository.save(officer));
    }

    @Override
    public OfficerResponse resetPassword(Long id, ResetPasswordRequest request) {
        User officer = getOfficerOrThrow(id);
        officer.setPassword(passwordEncoder.encode(request.getPassword()));
        return mapToResponse(userRepository.save(officer));
    }

    private User getOfficerOrThrow(Long id) {
        return userRepository.findByIdAndRole(id, Role.FIELD_OFFICER)
                .orElseThrow(() -> new ResourceNotFoundException("Field officer not found."));
    }

    private OfficerResponse mapToResponse(User officer) {
        return OfficerResponse.builder()
                .id(officer.getId())
                .name(officer.getName())
                .email(officer.getEmail())
                .phone(officer.getPhone())
                .active(officer.isActive())
                .createdAt(officer.getCreatedAt())
                .updatedAt(officer.getUpdatedAt())
                .build();
    }
}
