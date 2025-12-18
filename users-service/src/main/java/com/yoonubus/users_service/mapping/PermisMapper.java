package com.yoonubus.users_service.mapping;

import com.yoonubus.users_service.dto.PermisDto;
import com.yoonubus.users_service.entities.Permis;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface PermisMapper {

    PermisDto toDto(Permis permis);

    Permis toEntity(PermisDto dto);
}
