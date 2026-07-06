package com.agro.agroplatform.dto.response;

import com.agro.agroplatform.enums.Role;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AuthResponse {

    private String token;
    private Long id;
    private String name;
    private String email;
    private Role role;
    private String message;
}