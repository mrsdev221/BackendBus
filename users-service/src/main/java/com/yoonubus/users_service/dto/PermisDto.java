package com.yoonubus.users_service.dto;

import com.yoonubus.users_service.enums.CategoriePermis;
import lombok.*;

import java.util.Date;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class PermisDto {
    private Long id;
    private CategoriePermis categorie;   // <= IMPORTANT
    private String numero;
    private Date dateDelivrance;
    private Date dateExpiration;
}
