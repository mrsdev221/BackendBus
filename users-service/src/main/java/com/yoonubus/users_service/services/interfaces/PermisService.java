package com.yoonubus.users_service.services.interfaces;

import com.yoonubus.users_service.dto.PermisDto;

public interface PermisService {

    PermisDto createPermis(PermisDto dto);

    PermisDto updatePermis(Long id, PermisDto dto);

    PermisDto getPermisById(Long id);

    PermisDto getPermisByNumero(String numero);

    void deletePermis(Long id);
}
