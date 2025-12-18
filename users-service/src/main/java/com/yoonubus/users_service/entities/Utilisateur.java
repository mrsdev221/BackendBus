package com.yoonubus.users_service.entities;

import com.yoonubus.users_service.enums.Role;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.Date;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "utilisateurs")
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "user_type", discriminatorType = DiscriminatorType.STRING)
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Utilisateur implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 60, nullable = false)
    private String nom;

    @Column(length = 60, nullable = false)
    private String prenom;

    @Column(unique = true, nullable = false, length = 120)
    private String email;

    @Column(nullable = false)
    private String password;

    private String telephone;

    private String sexe;

    @Temporal(TemporalType.DATE)
    private Date dateNaissance;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(
            name = "roles_utilisateur",
            joinColumns = @JoinColumn(name = "id_utilisateur")
    )
    @Enumerated(EnumType.STRING)
    private Set<Role> roles = new HashSet<>();

    private boolean actif = true;
}
