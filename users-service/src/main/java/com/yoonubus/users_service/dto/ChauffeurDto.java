package com.yoonubus.users_service.dto;

import com.yoonubus.users_service.enums.EtatChauffeur;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@NoArgsConstructor
public class ChauffeurDto extends UtilisateurDto {
    private EtatChauffeur statut;
    private PermisDto permis;
}
