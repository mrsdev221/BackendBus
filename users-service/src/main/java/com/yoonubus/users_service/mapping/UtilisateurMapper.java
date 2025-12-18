package com.yoonubus.users_service.mapping;

import com.yoonubus.users_service.dto.UtilisateurDto;
import com.yoonubus.users_service.entities.Utilisateur;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UtilisateurMapper {

    // Seulement entity -> dto
    UtilisateurDto toDto(Utilisateur utilisateur);
    Utilisateur toEntity(UtilisateurDto utilisateurDto);
}
