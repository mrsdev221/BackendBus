package com.yoonubus.users_service.entities;

import com.yoonubus.users_service.enums.CategoriePermis;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Entity
@Data
@NoArgsConstructor
public class Permis {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    private CategoriePermis categorie;

    private String numero;

    @Temporal(TemporalType.DATE)
    private Date dateDelivrance;

    @Temporal(TemporalType.DATE)
    private Date dateExpiration;
}
