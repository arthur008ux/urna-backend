package com.arthur.urna.service;

import com.arthur.urna.model.Administrador;
import com.arthur.urna.repository.AdministradorRepository;
import org.springframework.stereotype.Service;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import java.util.List;

@Service
public class AdministradorService {

    private final AdministradorRepository administradorRepository;

    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public AdministradorService(AdministradorRepository administradorRepository) {
        this.administradorRepository = administradorRepository;
    }

    public Administrador login(String login, String senha){

        Administrador admin = administradorRepository.findByLogin(login);

        if(admin != null
                && admin.getAtivo()
                && passwordEncoder.matches(senha, admin.getSenhaHash())){

            return admin;
        }

        return null;
    }

    public Administrador salvar(Administrador administrador){

        String senhaHash = passwordEncoder.encode(administrador.getSenhaHash());
        administrador.setSenhaHash(senhaHash);

        return administradorRepository.save(administrador);
    }

    public List<Administrador> listarTodos(){
        return administradorRepository.findAll();
    }

}