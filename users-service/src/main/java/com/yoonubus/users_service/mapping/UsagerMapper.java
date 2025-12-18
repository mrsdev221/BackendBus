package com.yoonubus.users_service.mapping;

import com.yoonubus.users_service.dto.UsagerDto;
import com.yoonubus.users_service.entities.Usager;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UsagerMapper {

    UsagerDto toDto(Usager usager);

    Usager toEntity(UsagerDto dto);
}
