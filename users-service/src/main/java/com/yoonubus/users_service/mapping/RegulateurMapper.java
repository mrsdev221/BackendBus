package com.yoonubus.users_service.mapping;

import com.yoonubus.users_service.dto.RegulateurDto;
import com.yoonubus.users_service.entities.Regulateur;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface RegulateurMapper {

    RegulateurDto toDto(Regulateur regulateur);

    Regulateur toEntity(RegulateurDto dto);
}
