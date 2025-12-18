package com.yoonubus.users_service.repositories;

import com.yoonubus.users_service.entities.Administrateur;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AdministrateurRepository extends JpaRepository<Administrateur, Long> {
}
