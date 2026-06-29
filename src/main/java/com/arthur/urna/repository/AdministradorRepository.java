package com.arthur.urna.repository;

import com.arthur.urna.model.Administrador;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AdministradorRepository extends JpaRepository<Administrador, Long> {

    Administrador findByLogin(String login);

}