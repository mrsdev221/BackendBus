package com.yoonubus.users_service.mapping;

import com.yoonubus.users_service.dto.AdministrateurDto;
import com.yoonubus.users_service.entities.Administrateur;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface AdministrateurMapper {

    AdministrateurDto toDto(Administrateur administrateur);

    Administrateur toEntity(AdministrateurDto dto);
}
