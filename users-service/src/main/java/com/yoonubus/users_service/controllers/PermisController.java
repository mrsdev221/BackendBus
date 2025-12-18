package com.yoonubus.users_service.controllers;

import com.yoonubus.users_service.dto.PermisDto;
import com.yoonubus.users_service.services.interfaces.PermisService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/permis")
@RequiredArgsConstructor
public class PermisController {

    private final PermisService permisService;

    @PostMapping
    public PermisDto create(@RequestBody PermisDto dto) {
        return permisService.createPermis(dto);
    }

    @GetMapping("/{id}")
    public PermisDto getById(@PathVariable Long id) {
        return permisService.getPermisById(id);
    }

    @GetMapping("/numero/{numero}")
    public PermisDto getByNumero(@PathVariable String numero) {
        return permisService.getPermisByNumero(numero);
    }

    @PutMapping("/{id}")
    public PermisDto update(@PathVariable Long id, @RequestBody PermisDto dto) {
        return permisService.updatePermis(id, dto);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        permisService.deletePermis(id);
    }
}
