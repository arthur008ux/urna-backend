package com.arthur.urna.controller;

import com.arthur.urna.model.Administrador;
import com.arthur.urna.service.AdministradorService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*") // 🔥
@RestController
@RequestMapping("/admin")
public class AuthController {

    private final AdministradorService administradorService;

    public AuthController(AdministradorService administradorService) {
        this.administradorService = administradorService;
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Administrador administrador){

        Administrador admin = administradorService.login(
                administrador.getLogin(),
                administrador.getSenhaHash()
        );

        if(admin != null){
            return ResponseEntity.ok(admin);
        }

        return ResponseEntity.status(401).body("Login inválido");
    }

    @PostMapping("/criar")
    public ResponseEntity<Administrador> criar(@RequestBody Administrador administrador){

        Administrador novoAdmin = administradorService.salvar(administrador);

        return ResponseEntity.ok(novoAdmin);
    }

    @GetMapping("/listar")
    public ResponseEntity<List<Administrador>> listar(){

        List<Administrador> admins = administradorService.listarTodos();

        return ResponseEntity.ok(admins);
    }

}