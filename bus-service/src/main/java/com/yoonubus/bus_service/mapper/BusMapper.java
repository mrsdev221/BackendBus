package com.yoonubus.bus_service.mapper;

import com.yoonubus.bus_service.dto.AffectationDto;
import com.yoonubus.bus_service.dto.BusDto;
import com.yoonubus.bus_service.entities.Affectation;
import com.yoonubus.bus_service.entities.Bus;
import org.mapstruct.Mapper;

@Mapper
public interface BusMapper {
    BusDto toResponseDto(Bus bus);
    Bus toBus(BusDto busDto);

}
