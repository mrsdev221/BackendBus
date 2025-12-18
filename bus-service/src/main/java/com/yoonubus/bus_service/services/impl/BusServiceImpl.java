package com.yoonubus.bus_service.services.impl;

import com.yoonubus.bus_service.dto.BusDto;
import com.yoonubus.bus_service.entities.Bus;
import com.yoonubus.bus_service.exceptions.ResourceNotFoundException;
import com.yoonubus.bus_service.mapper.BusMapper;
import com.yoonubus.bus_service.repositories.BusRepository;
import com.yoonubus.bus_service.services.BusService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BusServiceImpl implements BusService {

    private final BusRepository busRepository;
    private final BusMapper busMapper;

    @Override
    public BusDto create(BusDto dto) {
//        Bus bus = busMapper.toBus(dto);
        Bus bus = new Bus();
        bus.setImmatriculation( dto.getImmatriculation() );
        bus.setNumeroBus( dto.getNumeroBus() );
        bus.setEtat( dto.getEtat() );
        bus.setPositionGps( dto.getPositionGps() );

        return busMapper.toResponseDto(busRepository.save(bus));
    }

    @Override
    public BusDto update(Long id, BusDto dto) {
        Bus bus = busRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Bus introuvable"));

        bus.setImmatriculation(dto.getImmatriculation());
        bus.setNumeroBus(dto.getNumeroBus());
        bus.setEtat(dto.getEtat());
        bus.setPositionGps(dto.getPositionGps());

        return busMapper.toResponseDto(busRepository.save(bus));
    }

    @Override
    public BusDto get(Long id) {
        return busRepository.findById(id)
                .map(busMapper::toResponseDto)
                .orElseThrow(() -> new ResourceNotFoundException("Bus introuvable"));
    }

    @Override
    public List<BusDto> getAll() {
        return busRepository.findAll()
                .stream()
                .map(busMapper::toResponseDto)
                .toList();
    }

    @Override
    public void delete(Long id) {
        busRepository.deleteById(id);
    }
}
