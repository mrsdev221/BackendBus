package com.yoonubus.users_service.services.impl;

import com.yoonubus.users_service.dto.UtilisateurDto;
import com.yoonubus.users_service.entities.Utilisateur;
import com.yoonubus.users_service.exceptions.ResourceNotFoundException;
import com.yoonubus.users_service.mapping.UtilisateurMapper;
import com.yoonubus.users_service.repositories.UtilisateurRepository;
import com.yoonubus.users_service.services.interfaces.UtilisateurService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UtilisateurServiceImpl implements UtilisateurService {

    private final UtilisateurRepository utilisateurRepository;
    private final UtilisateurMapper utilisateurMapper;
    private final PasswordEncoder passwordEncoder;

    @Override
    public UtilisateurDto createUtilisateur(UtilisateurDto dto, String password) {

        // Vérifier email déjà utilisé
        if (utilisateurRepository.existsByEmail(dto.getEmail())) {
            throw new RuntimeException("Cet email est déjà utilisé !");
        }

        // Convert DTO -> Entity
        Utilisateur utilisateur = utilisateurMapper.toEntity(dto);
        utilisateur.setPassword(passwordEncoder.encode(password));

        // Sauvegarder
        Utilisateur saved = utilisateurRepository.save(utilisateur);

        return utilisateurMapper.toDto(saved);
    }

    @Override
    public UtilisateurDto updateUtilisateur(Long id, UtilisateurDto dto) {
        Utilisateur utilisateur = utilisateurRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Utilisateur introuvable"));

        utilisateur.setNom(dto.getNom());
        utilisateur.setPrenom(dto.getPrenom());
        utilisateur.setTelephone(dto.getTelephone());
        utilisateur.setSexe(dto.getSexe());
        utilisateur.setRoles(dto.getRoles());
        utilisateur.setActif(dto.isActif());
        utilisateur.setDateNaissance(dto.getDateNaissance());

        Utilisateur updated = utilisateurRepository.save(utilisateur);

        return utilisateurMapper.toDto(updated);
    }

    @Override
    public UtilisateurDto getUtilisateurById(Long id) {
        Utilisateur utilisateur = utilisateurRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Utilisateur introuvable"));

        return utilisateurMapper.toDto(utilisateur);
    }

    @Override
    public List<UtilisateurDto> getAllUtilisateurs() {
        return utilisateurRepository.findAll()
                .stream()
                .map(utilisateurMapper::toDto)
                .toList();
    }

    @Override
    public void deleteUtilisateur(Long id) {
        utilisateurRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Utilisateur introuvable"));

        utilisateurRepository.deleteById(id);
    }
}
