package com.arthur.urna.repository;

import com.arthur.urna.model.Candidato;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CandidatoRepository extends JpaRepository<Candidato, Long> {

    List<Candidato> findByChapaId(Long chapaId);

}