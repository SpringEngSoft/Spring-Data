package com.exemplo.usuariosimples.controller;

import com.exemplo.usuariosimples.dto.ProfessorRequestDTO;
import com.exemplo.usuariosimples.dto.ProfessorResponseDTO;
import com.exemplo.usuariosimples.service.ProfessorService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/professores")
public class ProfessorController {

    private final ProfessorService service;

    public ProfessorController(ProfessorService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ProfessorResponseDTO criar(@Valid @RequestBody ProfessorRequestDTO dto) {
        return service.salvar(dto);
    }

    @GetMapping
    public List<ProfessorResponseDTO> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public ProfessorResponseDTO buscar(@PathVariable Long id) {
        return service.buscar(id);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        service.deletar(id);
    }
}