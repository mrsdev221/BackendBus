package com.yoonubus.bus_service.entities;

import com.yoonubus.bus_service.enums.EtatBus;
import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;
import java.util.List;

@Entity
@Table(name = "bus")
@Getter
@Setter
@NoArgsConstructor @AllArgsConstructor
//@Builder
public class Bus implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 20)
    private String immatriculation;

    @Column(length = 10)
    private String numeroBus;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private EtatBus etat = EtatBus.EN_SERVICE;

    @Column(length = 100)
    private String positionGps;

    @OneToMany(mappedBy = "bus")
    private List<Affectation> affectations;

    @OneToMany(mappedBy = "bus")
    private List<Incident> incidents;
}
