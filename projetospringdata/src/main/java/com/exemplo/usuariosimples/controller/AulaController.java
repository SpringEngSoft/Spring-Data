package com.exemplo.usuariosimples.controller;

import com.exemplo.usuariosimples.dto.AulaRequestDTO;
import com.exemplo.usuariosimples.dto.AulaResponseDTO;
import com.exemplo.usuariosimples.service.AulaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/aulas")
public class AulaController {

    private final AulaService service;

    public AulaController(AulaService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public AulaResponseDTO criar(@Valid @RequestBody AulaRequestDTO dto) {
        return service.salvar(dto);
    }

    @GetMapping
    public List<AulaResponseDTO> listar() {
        return service.listar();
    }

    @GetMapping("/curso/{cursoId}")
    public List<AulaResponseDTO> listarPorCurso(@PathVariable Long cursoId) {
        return service.listarPorCurso(cursoId);
    }

    @GetMapping("/{id}")
    public AulaResponseDTO buscar(@PathVariable Long id) {
        return service.buscar(id);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        service.deletar(id);
    }
}