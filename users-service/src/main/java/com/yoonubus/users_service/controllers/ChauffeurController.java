package com.yoonubus.users_service.controllers;

import com.yoonubus.users_service.dto.ChauffeurDto;
import com.yoonubus.users_service.enums.EtatChauffeur;
import com.yoonubus.users_service.services.interfaces.ChauffeurService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/chauffeurs")
@RequiredArgsConstructor
public class ChauffeurController {

    private final ChauffeurService chauffeurService;

    @PostMapping
    public ChauffeurDto create(@RequestBody ChauffeurDto dto) {
        return chauffeurService.createChauffeur(dto);
    }

    @GetMapping("/{id}")
    public ChauffeurDto getById(@PathVariable Long id) {
        return chauffeurService.getChauffeurById(id);
    }

    @GetMapping
    public List<ChauffeurDto> getAll() {
        return chauffeurService.getAllChauffeurs();
    }

    @PutMapping("/{id}")
    public ChauffeurDto update(@PathVariable Long id, @RequestBody ChauffeurDto dto) {
        return chauffeurService.updateChauffeur(id, dto);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        chauffeurService.deleteChauffeur(id);
    }

    @GetMapping("/statut/{statut}")
    public List<ChauffeurDto> getByStatut(@PathVariable EtatChauffeur statut) {
        return chauffeurService.getChauffeursByStatut(statut);
    }
}
