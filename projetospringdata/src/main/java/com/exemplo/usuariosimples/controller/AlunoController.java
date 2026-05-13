package com.exemplo.usuariosimples.controller;

import com.exemplo.usuariosimples.dto.AlunoRequestDTO;
import com.exemplo.usuariosimples.dto.AlunoResponseDTO;
import com.exemplo.usuariosimples.service.AlunoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/alunos")
public class AlunoController {

    private final AlunoService service;

    public AlunoController(AlunoService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public AlunoResponseDTO criar(@Valid @RequestBody AlunoRequestDTO dto) {
        return service.salvar(dto);
    }

    @GetMapping
    public List<AlunoResponseDTO> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public AlunoResponseDTO buscar(@PathVariable Long id) {
        return service.buscar(id);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        service.deletar(id);
    }
}