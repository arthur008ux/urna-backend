package com.arthur.urna.service;

import com.arthur.urna.model.Candidato;
import com.arthur.urna.model.Chapa;
import com.arthur.urna.repository.CandidatoRepository;
import com.arthur.urna.repository.ChapaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CandidatoService {

    private final CandidatoRepository repository;
    private final ChapaRepository chapaRepository;

    public CandidatoService(CandidatoRepository repository, ChapaRepository chapaRepository) {
        this.repository = repository;
        this.chapaRepository = chapaRepository;
    }

    // 🔥 CRIAR CANDIDATO
    public Candidato criar(Candidato candidato) {

        // garantir que a chapa existe
        Long chapaId = candidato.getChapa().getId();

        Chapa chapa = chapaRepository.findById(chapaId)
                .orElseThrow(() -> new RuntimeException("Chapa não encontrada"));

        candidato.setChapa(chapa);

        return repository.save(candidato);
    }

    // 🔥 LISTAR TODOS
    public List<Candidato> listar() {
        return repository.findAll();
    }

    // 🔥 LISTAR POR CHAPA
    public List<Candidato> listarPorChapa(Long chapaId) {
        return repository.findByChapaId(chapaId);
    }

    // 🔥 DELETAR
    public void deletar(Long id) {
        repository.deleteById(id);
    }
}