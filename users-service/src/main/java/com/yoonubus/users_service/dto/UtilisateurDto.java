package com.yoonubus.users_service.dto;

import com.yoonubus.users_service.enums.Role;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;
import java.util.Set;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UtilisateurDto {
    private Long id;
    private String nom;
    private String prenom;
    private String email;
    private String password;
    private String telephone;
    private String sexe;
    private Date dateNaissance;
    private Set<Role> roles;
    private boolean actif;
}
