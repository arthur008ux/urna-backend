package com.arthur.urna.controller;

import com.arthur.urna.model.Candidato;
import com.arthur.urna.service.CandidatoService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/candidatos")
@CrossOrigin(origins = "*")
public class CandidatoController {

    private final CandidatoService service;

    public CandidatoController(CandidatoService service) {
        this.service = service;
    }

    // 🔒 FUNÇÃO DE VERIFICAÇÃO (evita repetir código)
    private boolean naoAutorizado(HttpServletRequest request) {
        String auth = request.getHeader("Authorization");
        return (auth == null || !auth.equals("logado"));
    }

    // 🔥 CRIAR (PROTEGIDO)
    @PostMapping("/criar")
    public ResponseEntity<?> criar(@RequestBody Candidato candidato, HttpServletRequest request) {

        System.out.println("HEADER: " + request.getHeader("Authorization"));
        if (naoAutorizado(request)) {
            return ResponseEntity.status(401).body("Não autorizado");
        }

        try {
            return ResponseEntity.ok(service.criar(candidato));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }

    }

    // 🔓 LISTAR TODOS (ABERTO)
    @GetMapping("/listar")
    public ResponseEntity<List<Candidato>> listar() {
        return ResponseEntity.ok(service.listar());
    }

    // 🔓 LISTAR POR CHAPA (ABERTO)
    @GetMapping("/chapa/{id}")
    public ResponseEntity<List<Candidato>> listarPorChapa(@PathVariable Long id) {
        return ResponseEntity.ok(service.listarPorChapa(id));
    }

    // 🔒 DELETAR (PROTEGIDO)
    @DeleteMapping("/deletar/{id}")
    public ResponseEntity<?> deletar(@PathVariable Long id, HttpServletRequest request) {

        if (naoAutorizado(request)) {
            return ResponseEntity.status(401).body("Não autorizado");
        }

        service.deletar(id);
        return ResponseEntity.ok("Candidato deletado");
    }
}