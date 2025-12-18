package com.yoonubus.users_service.services.impl;

import com.yoonubus.users_service.dto.PermisDto;
import com.yoonubus.users_service.entities.Permis;
import com.yoonubus.users_service.exceptions.ResourceNotFoundException;
import com.yoonubus.users_service.mapping.PermisMapper;
import com.yoonubus.users_service.repositories.PermisRepository;
import com.yoonubus.users_service.services.interfaces.PermisService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PermisServiceImpl implements PermisService {

    private final PermisRepository permisRepository;
    private final PermisMapper permisMapper;

    @Override
    public PermisDto createPermis(PermisDto dto) {
        Permis permis = permisMapper.toEntity(dto);
        Permis saved = permisRepository.save(permis);
        return permisMapper.toDto(saved);
    }

    @Override
    public PermisDto updatePermis(Long id, PermisDto dto) {
        Permis permis = permisRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Permis introuvable"));

        permis.setCategorie(dto.getCategorie());
        permis.setNumero(dto.getNumero());
        permis.setDateDelivrance(dto.getDateDelivrance());
        permis.setDateExpiration(dto.getDateExpiration());

        Permis updated = permisRepository.save(permis);

        return permisMapper.toDto(updated);
    }

    @Override
    public PermisDto getPermisById(Long id) {
        Permis permis = permisRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Permis introuvable"));

        return permisMapper.toDto(permis);
    }

    @Override
    public PermisDto getPermisByNumero(String numero) {
        Permis permis = permisRepository.findByNumero(numero)
                .orElseThrow(() -> new ResourceNotFoundException("Permis introuvable"));

        return permisMapper.toDto(permis);
    }

    @Override
    public void deletePermis(Long id) {
        permisRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Permis introuvable"));

        permisRepository.deleteById(id);
    }
}
