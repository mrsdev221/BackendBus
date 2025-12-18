package com.yoonubus.users_service.controllers;

import com.yoonubus.users_service.dto.UtilisateurDto;
import com.yoonubus.users_service.services.interfaces.UtilisateurService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/utilisateurs")
@RequiredArgsConstructor
public class UtilisateurController {

    private final UtilisateurService utilisateurService;

    @PostMapping
    public UtilisateurDto create(@RequestBody UtilisateurDto dto) {
        // pas de mot de passe ici → login/register géré dans AuthController
        return utilisateurService.createUtilisateur(dto, "default123");
    }

    @GetMapping("/{id}")
    public UtilisateurDto getById(@PathVariable Long id) {
        return utilisateurService.getUtilisateurById(id);
    }

    @GetMapping
    public List<UtilisateurDto> getAll() {
        return utilisateurService.getAllUtilisateurs();
    }

    @PutMapping("/{id}")
    public UtilisateurDto update(@PathVariable Long id, @RequestBody UtilisateurDto dto) {
        return utilisateurService.updateUtilisateur(id, dto);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        utilisateurService.deleteUtilisateur(id);
    }
}
