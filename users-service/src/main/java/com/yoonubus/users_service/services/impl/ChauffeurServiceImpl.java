package com.yoonubus.users_service.services.impl;

import com.yoonubus.users_service.dto.ChauffeurDto;
import com.yoonubus.users_service.entities.Chauffeur;
import com.yoonubus.users_service.enums.EtatChauffeur;
import com.yoonubus.users_service.exceptions.ResourceNotFoundException;
import com.yoonubus.users_service.mapping.ChauffeurMapper;
import com.yoonubus.users_service.repositories.ChauffeurRepository;
import com.yoonubus.users_service.services.interfaces.ChauffeurService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ChauffeurServiceImpl implements ChauffeurService {

    private final ChauffeurRepository chauffeurRepository;
    private final ChauffeurMapper chauffeurMapper;

    @Override
    public ChauffeurDto createChauffeur(ChauffeurDto dto) {
        Chauffeur chauffeur = chauffeurMapper.toEntity(dto);

        chauffeur.setStatut(dto.getStatut()); // EN_LIGNE / HORS_LIGNE

        Chauffeur saved = chauffeurRepository.save(chauffeur);

        return chauffeurMapper.toDto(saved);
    }

    @Override
    public ChauffeurDto updateChauffeur(Long id, ChauffeurDto dto) {
        Chauffeur chauffeur = chauffeurRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Chauffeur introuvable"));

        chauffeur.setNom(dto.getNom());
        chauffeur.setPrenom(dto.getPrenom());
        chauffeur.setTelephone(dto.getTelephone());
        chauffeur.setStatut(dto.getStatut());
        chauffeur.setRoles(dto.getRoles());
        chauffeur.setSexe(dto.getSexe());
        chauffeur.setDateNaissance(dto.getDateNaissance());
        chauffeur.setPermis(chauffeurMapper.toEntity(dto).getPermis());

        Chauffeur updated = chauffeurRepository.save(chauffeur);

        return chauffeurMapper.toDto(updated);
    }

    @Override
    public ChauffeurDto getChauffeurById(Long id) {
        Chauffeur chauffeur = chauffeurRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Chauffeur introuvable"));

        return chauffeurMapper.toDto(chauffeur);
    }

    @Override
    public List<ChauffeurDto> getAllChauffeurs() {
        return chauffeurRepository.findAll()
                .stream()
                .map(chauffeurMapper::toDto)
                .toList();
    }

    @Override
    public List<ChauffeurDto> getChauffeursByStatut(EtatChauffeur statut) {
        return chauffeurRepository.findByStatut(statut)
                .stream()
                .map(chauffeurMapper::toDto)
                .toList();
    }

    @Override
    public void deleteChauffeur(Long id) {
        chauffeurRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Chauffeur introuvable"));

        chauffeurRepository.deleteById(id);
    }
}
