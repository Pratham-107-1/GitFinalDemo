package com.adelevate.dtos.auth;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter
@AllArgsConstructor
public class AuthLoginResponseDto {

    private String token;   // ✅ JWT token
    private String role;    // ✅ Role of user (ADMIN / CUSTOMER / VENDOR)
    private String email;   // ✅ Optional: return email for confirmation
}
