package com.arthur.urna.controller;

import com.arthur.urna.model.Chapa;
import com.arthur.urna.service.ChapaService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/chapas")
@CrossOrigin(origins = "*")
public class ChapaController {

    private final ChapaService service;

    public ChapaController(ChapaService service) {
        this.service = service;
    }

    // CRIAR
    @PostMapping("/criar")
    public ResponseEntity<?> criar(
            @RequestBody Chapa chapa,
            HttpServletRequest request
    ) {

        String auth = request.getHeader("Authorization");

        if (auth == null || !auth.equals("logado")) {
            return ResponseEntity
                    .status(401)
                    .body("Não autorizado");
        }

        try {

            return ResponseEntity.ok(
                    service.criar(chapa)
            );

        } catch (Exception e) {

            return ResponseEntity
                    .badRequest()
                    .body(e.getMessage());
        }
    }

    // LISTAR
    @GetMapping("/listar")
    public ResponseEntity<List<Chapa>> listar() {

        return ResponseEntity.ok(
                service.listar()
        );
    }

    // BUSCAR
    @GetMapping("/{id}")
    public ResponseEntity<?> buscar(
            @PathVariable Long id
    ) {

        try {

            return ResponseEntity.ok(
                    service.buscarPorId(id)
            );

        } catch (Exception e) {

            return ResponseEntity
                    .status(404)
                    .body(e.getMessage());
        }
    }

    // EDITAR
    @PutMapping("/editar/{id}")
    public ResponseEntity<?> editar(
            @PathVariable Long id,
            @RequestBody Chapa chapa
    ) {

        try {

            return ResponseEntity.ok(
                    service.editar(id, chapa)
            );

        } catch (Exception e) {

            return ResponseEntity
                    .badRequest()
                    .body(e.getMessage());
        }
    }

    // EXCLUIR
    @DeleteMapping("/deletar/{id}")
    public ResponseEntity<String> deletar(
            @PathVariable Long id
    ) {

        service.deletar(id);

        return ResponseEntity.ok(
                "Chapa deletada com sucesso"
        );
    }

    // STATUS
    @PutMapping("/status/{id}")
    public ResponseEntity<Chapa> alterarStatus(
            @PathVariable Long id,
            @RequestParam Boolean ativo
    ) {

        return ResponseEntity.ok(
                service.alterarStatus(
                        id,
                        ativo
                )
        );
    }
}