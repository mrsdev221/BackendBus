package com.yoonubus.users_service.entities;

import com.yoonubus.users_service.enums.EtatChauffeur;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@DiscriminatorValue("CHAUFFEUR")
@Data
@NoArgsConstructor
public class Chauffeur extends Utilisateur {

    @Enumerated(EnumType.STRING)
    private EtatChauffeur statut = EtatChauffeur.HORS_LIGNE;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "permis_id")
    private Permis permis;
}
