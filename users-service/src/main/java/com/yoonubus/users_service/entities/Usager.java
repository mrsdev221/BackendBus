package com.yoonubus.users_service.entities;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@DiscriminatorValue("USAGER")
@Data
@NoArgsConstructor
public class Usager extends Utilisateur {
}
