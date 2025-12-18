package com.yoonubus.users_service.mapping;

import com.yoonubus.users_service.dto.ReceveurDto;
import com.yoonubus.users_service.entities.Receveur;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ReceveurMapper {

    ReceveurDto toDto(Receveur receveur);

    Receveur toEntity(ReceveurDto dto);
}
