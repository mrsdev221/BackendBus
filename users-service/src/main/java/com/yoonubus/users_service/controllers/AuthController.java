package com.yoonubus.users_service.controllers;

import com.yoonubus.users_service.dto.UtilisateurDto;
import com.yoonubus.users_service.dto.auth.AuthResponse;
import com.yoonubus.users_service.dto.auth.LoginRequest;
import com.yoonubus.users_service.dto.auth.RegisterRequest;
import com.yoonubus.users_service.security.JwtUtil;
import com.yoonubus.users_service.security.CustomUserDetailsService;
import com.yoonubus.users_service.services.interfaces.UtilisateurService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UtilisateurService utilisateurService;
    private final AuthenticationManager authenticationManager;
    private final CustomUserDetailsService userDetailsService;
    private final JwtUtil jwtUtil;

    @PostMapping("/register")
    public AuthResponse register(@RequestBody RegisterRequest request) {

        UtilisateurDto dto = new UtilisateurDto();
        dto.setNom(request.getNom());
        dto.setPrenom(request.getPrenom());
        dto.setEmail(request.getEmail());
        dto.setTelephone(request.getTelephone());
        dto.setSexe(request.getSexe());
        dto.setRoles(request.getRoles());

        UtilisateurDto saved = utilisateurService.createUtilisateur(dto, request.getPassword());

        String token = jwtUtil.generateToken(saved.getEmail());

        return new AuthResponse(token, saved);
    }

    @PostMapping("/login")
    public AuthResponse login(@RequestBody LoginRequest request) {

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword())
        );

        UserDetails userDetails = userDetailsService.loadUserByUsername(request.getEmail());

        String token = jwtUtil.generateToken(userDetails.getUsername());

        UtilisateurDto utilisateur = utilisateurService
                .getAllUtilisateurs()
                .stream()
                .filter(u -> u.getEmail().equals(request.getEmail()))
                .findFirst()
                .orElse(null);

        return new AuthResponse(token, utilisateur);
    }
}
