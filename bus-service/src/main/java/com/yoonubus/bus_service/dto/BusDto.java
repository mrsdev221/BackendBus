package com.yoonubus.bus_service.dto;

import com.yoonubus.bus_service.enums.EtatBus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BusDto {
    private Long id;
    @NotBlank(message = "L'immatriculation est obligatoire")
    private String immatriculation;
    @NotBlank(message = "Le numero est obligatoire")
    private String numeroBus;
    @NotNull(message = "L'etat est obligatoire")
    private EtatBus etat;
    @NotBlank(message = "La position est obligatoire")
    private String positionGps;
}
