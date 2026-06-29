package com.arthur.urna.service;

import com.arthur.urna.model.Candidato;
import com.arthur.urna.model.Chapa;
import com.arthur.urna.repository.ChapaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ChapaService {

    private final ChapaRepository repository;

    public ChapaService(ChapaRepository repository) {
        this.repository = repository;
    }

    // CRIAR CHAPA
    public Chapa criar(Chapa chapa) {

        if (repository.findByNumero(chapa.getNumero()).isPresent()) {
            throw new RuntimeException("Número da chapa já existe");
        }

        if (chapa.getCandidatos() != null) {

            for (Candidato candidato : chapa.getCandidatos()) {
                candidato.setChapa(chapa);
            }

        }

        return repository.save(chapa);
    }

    // LISTAR TODAS
    public List<Chapa> listar() {
        return repository.findAll();
    }

    // BUSCAR POR ID
    public Chapa buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Chapa não encontrada"));
    }

    // EDITAR
    public Chapa editar(Long id, Chapa novaChapa) {

        Chapa chapa = buscarPorId(id);

        chapa.setNome(novaChapa.getNome());
        chapa.setNumero(novaChapa.getNumero());

        return repository.save(chapa);
    }

    // DELETAR
    public void deletar(Long id) {

        Chapa chapa = buscarPorId(id);

        repository.delete(chapa);
    }

    // ATIVAR / DESATIVAR
    public Chapa alterarStatus(Long id, Boolean ativo) {

        Chapa chapa = buscarPorId(id);

        chapa.setAtivo(ativo);

        return repository.save(chapa);
    }
}