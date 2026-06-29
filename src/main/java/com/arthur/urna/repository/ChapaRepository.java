package com.arthur.urna.repository;

import com.arthur.urna.model.Chapa;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ChapaRepository extends JpaRepository<Chapa, Long> {

    Optional<Chapa> findByNumero(Integer numero);

}