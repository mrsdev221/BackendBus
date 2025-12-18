package com.yoonubus.users_service.entities;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@DiscriminatorValue("REGULATEUR")
@Data
@NoArgsConstructor
public class Regulateur extends Utilisateur {
}
