package com.yoonubus.users_service.dto.auth;

import com.yoonubus.users_service.dto.UtilisateurDto;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AuthResponse {
    private String token;
    private UtilisateurDto utilisateur;
}
