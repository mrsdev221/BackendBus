package com.yoonubus.users_service.services.interfaces;

import com.yoonubus.users_service.dto.ChauffeurDto;
import com.yoonubus.users_service.enums.EtatChauffeur;

import java.util.List;

public interface ChauffeurService {

    ChauffeurDto createChauffeur(ChauffeurDto dto);

    ChauffeurDto updateChauffeur(Long id, ChauffeurDto dto);

    ChauffeurDto getChauffeurById(Long id);

    List<ChauffeurDto> getAllChauffeurs();

    List<ChauffeurDto> getChauffeursByStatut(EtatChauffeur statut);

    void deleteChauffeur(Long id);
}
