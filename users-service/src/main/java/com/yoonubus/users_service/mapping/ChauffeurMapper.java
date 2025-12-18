package com.yoonubus.users_service.mapping;

import com.yoonubus.users_service.dto.ChauffeurDto;
import com.yoonubus.users_service.entities.Chauffeur;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring", uses = { PermisMapper.class })
public interface ChauffeurMapper {

    ChauffeurDto toDto(Chauffeur chauffeur);

    Chauffeur toEntity(ChauffeurDto dto);
}
