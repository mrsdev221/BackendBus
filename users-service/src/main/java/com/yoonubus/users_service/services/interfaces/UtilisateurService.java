package com.yoonubus.users_service.services.interfaces;

import com.yoonubus.users_service.dto.UtilisateurDto;
import java.util.List;

public interface UtilisateurService {

    UtilisateurDto createUtilisateur(UtilisateurDto dto, String password);

    UtilisateurDto updateUtilisateur(Long id, UtilisateurDto dto);

    UtilisateurDto getUtilisateurById(Long id);

    List<UtilisateurDto> getAllUtilisateurs();

    void deleteUtilisateur(Long id);
}
